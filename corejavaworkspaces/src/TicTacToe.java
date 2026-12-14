import java.util.Scanner;

public class TicTacToe {
	private static final char EMPTY = ' ';
	private char[][] board;
	private char currentPlayer;

	public TicTacToe() {
		board = new char[3][3];
		currentPlayer = 'X';
		initializeBoard();
	}

	private void initializeBoard() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j] = EMPTY;
			}
		}
	}

	public void printBoard() {
		System.out.println("-------------");
		for (int i = 0; i < 3; i++) {
			System.out.print("| ");
			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j] + " | ");
			}
			System.out.println("\n-------------");
		}
	}

	public boolean placeMark(int row, int col) {
		if (row >= 0 && row < 3 && col >= 0 && col < 3) {
			if (board[row][col] == EMPTY) {
				board[row][col] = currentPlayer;
				return true;
			}
		}
		return false;
	}

	public void changePlayer() {
		currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
	}

	public boolean checkForWin() {
		return (checkRows() || checkColumns() || checkDiagonals());
	}

	private boolean checkRows() {
		for (int i = 0; i < 3; i++) {
			if (board[i][0] != EMPTY && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
				return true;
			}
		}
		return false;
	}

	private boolean checkColumns() {
		for (int j = 0; j < 3; j++) {
			if (board[0][j] != EMPTY && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
				return true;
			}
		}
		return false;
	}

	private boolean checkDiagonals() {
		boolean leftToRight = (board[0][0] != EMPTY && board[0][0] == board[1][1] && board[1][1] == board[2][2]);
		boolean rightToLeft = (board[0][2] != EMPTY && board[0][2] == board[1][1] && board[1][1] == board[2][0]);
		return leftToRight || rightToLeft;
	}

	public boolean isBoardFull() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == EMPTY) {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		TicTacToe game = new TicTacToe();
		Scanner scanner = new Scanner(System.in);
		boolean gameEnded = false;

		System.out.println("Tic-Tac-Toe Started! Enter row and column (0, 1, or 2) separated by a space.");

		while (!gameEnded) {
			game.printBoard();
			System.out.println("Player " + game.currentPlayer + ", enter your move (row col): ");

			if (!scanner.hasNextInt()) {
				System.out.println("Invalid input. Please enter numbers.");
				scanner.next();
				continue;
			}
			int row = scanner.nextInt();
			int col = scanner.nextInt();

			if (game.placeMark(row, col)) {
				if (game.checkForWin()) {
					game.printBoard();
					System.out.println("Player " + game.currentPlayer + " wins!");
					gameEnded = true;
				} else if (game.isBoardFull()) {
					game.printBoard();
					System.out.println("The game is a draw!");
					gameEnded = true;
				} else {
					game.changePlayer();
				}
			} else {
				System.out.println("Invalid move (out of bounds or cell occupied). Try again.");
			}
		}
		scanner.close();
	}
}