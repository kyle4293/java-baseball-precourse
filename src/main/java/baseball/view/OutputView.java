package baseball.view;

import baseball.domain.BaseballResult;

public class OutputView {
	public void printResult(BaseballResult result) {
		// TODO: format and print result
		throw new UnsupportedOperationException("TODO: implement printResult");
	}

	public void printGameEnd() {
		// TODO: print game end message
		throw new UnsupportedOperationException("TODO: implement printGameEnd");
	}

	public void printError(String message) {
		System.out.println("[ERROR] " + message);
	}
}
