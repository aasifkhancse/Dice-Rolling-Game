import java.util.*;

class DiceGame {
	public static class RollingDiceGame {
		private int totalRolls = 0;
		private int totalScore = 0;
		private int highestScore = 0;

		Random random = new Random();

		public void rollDice() {

			int result = random.nextInt(6) + 1;

			System.out.println("\nRolling Dice...");
			System.out.println("Your Dice Result: " + result);

			totalRolls++;
			totalScore += result;

			if (result > highestScore) {
				highestScore = result;
			}

			System.out.println("You got " + result + " points!");
		}

		public void showScore() {

			System.out.println("\n===== GAME SCORE =====");
			System.out.println("Total Rolls  : " + totalRolls);
			System.out.println("Total Score  : " + totalScore);
			System.out.println("Highest Roll : " + highestScore);
		}

		public void resetScore() {

			totalRolls = 0;
			totalScore = 0;
			highestScore = 0;

			System.out.println("\nScore Reset Successfully!");
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		RollingDiceGame game = new RollingDiceGame();

		int choice;

		do {

			System.out.println("\n===== DICE ROLLING GAME =====");
			System.out.println("1. Roll Dice");
			System.out.println("2. Show Score");
			System.out.println("3. Reset Score");
			System.out.println("4. Exit");

			System.out.print("Enter Choice: ");
			choice = sc.nextInt();

			switch (choice) {

			case 1:
				game.rollDice();
				break;

			case 2:
				game.showScore();
				break;

			case 3:
				game.resetScore();
				break;

			case 4:
				System.out.println("\nThank you for playing!");
				break;

			default:
				System.out.println("\nInvalid Choice! Try Again.");
			}

		} while (choice != 4);

		sc.close();
	}
}
