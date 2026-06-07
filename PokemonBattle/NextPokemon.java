import java.util.List;
import java.util.PriorityQueue;

public class NextPokemon {

	public static class RankedPokemon implements Comparable<RankedPokemon> {

		Pokemon pokemon;
		Move move;
		int position;
		int score;

		public RankedPokemon(Pokemon pokemon, Move move, int position, int score) {
			this.pokemon = pokemon;
			this.move = move;
			this.position = position;
			this.score = score;
		}

		@Override
		public int compareTo(RankedPokemon other) {
			return Integer.compare(other.score, this.score);
		}
	}

	public static class RankedMove {
		Move move;
		int moveScore;

		public RankedMove(Move move, int moveScore){
			this.move = move;
			this.moveScore = moveScore;
		}

	}

	public static PriorityQueue<RankedPokemon> TeamPicker(Pokemon pkInimigo, List<Pokemon> team){

		PriorityQueue<RankedPokemon> maxHeap = new PriorityQueue<>();
		RankedPokemon nextPk;
		int position = 0;

		for (Pokemon pokemon : team) {

			int pokemonScore = 0;

			RankedMove rankedMove = MovePicker(pkInimigo, pokemon);

			Move bestMove = rankedMove.move;
			int moveScore = rankedMove.moveScore;

			if (bestMove.category == Category.PHYSICAL) pokemonScore += (pokemon.attack/5) + ((pokemon.hp + pokemon.defense + pokemon.spDefense)/10);
			else if (bestMove.category == Category.SPECIAL) pokemonScore += (pokemon.spAttack/5) + ((pokemon.hp + pokemon.defense + pokemon.spDefense)/10);
			if(pkInimigo.speed < pokemon.speed) pokemonScore += 20;

			for (Type enemyType : pkInimigo.types) {
				double effectiveness = 1.0;
				for (Type myType : pokemon.types) {
					effectiveness *= TypeChart.get(enemyType, myType);
				}
				if (effectiveness == 4) pokemonScore += -20;
				else if (effectiveness == 2) pokemonScore += -10;
				else if (effectiveness == 1) pokemonScore += 0;
				else if (effectiveness == 0.5) pokemonScore += 10;
				else pokemonScore += 20;
			}

			nextPk = new RankedPokemon(pokemon, bestMove, position, (moveScore+pokemonScore));
			position++;
			maxHeap.add(nextPk);
		}
		return maxHeap;
	}

	public static RankedMove MovePicker(Pokemon pkInimigo, Pokemon pokemon){
		int moveScore = -40;
		Move bestMove = pokemon.moves.get(0);
		for (int i = 0; i < pokemon.moves.size(); i++) {

			double effectiveness = 1.0;
			int newScore = 0;

			for (Type enemyType : pkInimigo.types) {
				effectiveness *= TypeChart.get(
					pokemon.moves.get(i).type,
					enemyType
				);
			}

			if (effectiveness == 4) newScore = 40;
			else if (effectiveness == 2) newScore = 20;
			else if (effectiveness == 1) newScore = 0;
			else if (effectiveness == 0.5) newScore = -20;
			else newScore = -40;

			newScore += pokemon.moves.get(i).power/10;

			for (Type type : pokemon.types) {
				if(type == pokemon.moves.get(i).type) newScore += 10;
			}

			if(pokemon.moves.get(i).category == Category.STATUS) newScore = -80;

			if(newScore > moveScore){
				moveScore = newScore;
				bestMove = pokemon.moves.get(i);
			}
		}
		return new RankedMove(bestMove, moveScore);
	}
}
