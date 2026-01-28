package baseball.domain;

public record BaseballResult(int strike, int ball) {
	public static BaseballResult of(BaseballNumber computer, BaseballNumber guess) {
		// TODO: create result from numbers
		throw new UnsupportedOperationException("TODO: implement of");
	}

	public boolean isNothing() {
		// TODO: return true when strike and ball are both zero
		throw new UnsupportedOperationException("TODO: implement isNothing");
	}

	public boolean isGameEnd() {
		// TODO: return true when strike is 3
		throw new UnsupportedOperationException("TODO: implement isGameEnd");
	}
}
