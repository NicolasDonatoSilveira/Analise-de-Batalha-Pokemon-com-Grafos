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

	public static class RankedMove implements Comparable<RankedMove>{
		Move move;
		int moveScore;

		public RankedMove(Move move, int moveScore){
			this.move = move;
			this.moveScore = moveScore;
		}

		@Override
		public int compareTo(RankedMove other) {
			return Integer.compare(other.moveScore, this.moveScore);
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
		return MoveHeap(pkInimigo,pokemon).peek();
	}

	public static PriorityQueue<RankedMove> MoveHeap(Pokemon pkInimigo, Pokemon pokemon){
		PriorityQueue<RankedMove> maxHeap =
			new PriorityQueue<>();

		for (Move move : pokemon.moves) {

			double effectiveness = 1.0;
			int score = 0;

			for (Type enemyType : pkInimigo.types) {
				effectiveness *= TypeChart.get(
					move.type,
					enemyType
				);
			}

			if (effectiveness == 4) score = 40;
			else if (effectiveness == 2) score = 20;
			else if (effectiveness == 1) score = 0;
			else if (effectiveness == 0.5) score = -20;
			else score = -40;

			score += move.power / 10;

			for (Type type : pokemon.types) {
				if(type == move.type)
					score += 10;
			}

			if(move.category == Category.STATUS)
				score = -80;

			maxHeap.add(
				new RankedMove(move, score)
			);
		}

		return maxHeap;
	}
}
