package baseball.controller;

import baseball.domain.BaseballNumber;
import baseball.domain.BaseballResult;
import baseball.view.InputView;
import baseball.view.OutputView;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BaseballGameController {
	private final InputView inputView;
	private final OutputView outputView;

	public static BaseballGameController create() {
		// TODO: create default dependencies
		return new BaseballGameController(new InputView(), new OutputView());
	}

	public void play() {
		// TODO: implement game loop
		throw new UnsupportedOperationException("TODO: implement play loop");
	}

	private void playGame(BaseballNumber computer) {
		// TODO: implement round loop
		throw new UnsupportedOperationException("TODO: implement playGame");
	}

	private BaseballNumber readValidGuess() {
		// TODO: implement input validation loop
		throw new UnsupportedOperationException("TODO: implement readValidGuess");
	}

	private boolean shouldEnd() {
		// TODO: implement restart/quit loop
		throw new UnsupportedOperationException("TODO: implement shouldEnd");
	}

	private void printResult(BaseballResult result) {
		// TODO: implement result formatting in OutputView
		throw new UnsupportedOperationException("TODO: implement printResult");
	}
}
