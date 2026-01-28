package baseball.domain;

import java.util.List;

import lombok.Getter;

@Getter
public class BaseballNumber {
	private final List<Integer> digits;

	private BaseballNumber(List<Integer> digits) {
		this.digits = digits;
	}

	public static BaseballNumber from(String input) {
		// TODO: parse and validate input
		throw new UnsupportedOperationException("TODO: implement from");
	}

	public static BaseballNumber random() {
		// TODO: generate 3 unique digits between 1 and 9
		throw new UnsupportedOperationException("TODO: implement random");
	}

	public int strikeCount(BaseballNumber guess) {
		// TODO: calculate strikes
		throw new UnsupportedOperationException("TODO: implement strikeCount");
	}

	public int ballCount(BaseballNumber guess) {
		// TODO: calculate balls
		throw new UnsupportedOperationException("TODO: implement ballCount");
	}

	public boolean contains(int digit) {
		// TODO: check if digit exists
		throw new UnsupportedOperationException("TODO: implement contains");
	}

	public int digitAt(int index) {
		return digits.get(index);
	}
}
