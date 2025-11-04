import java.util.ArrayList;

/**
 * @author hanae
 *
 */


public class PasswordCheckerUtility {

	public static void comparePasswords(String password, String passwordConfirm) throws UnmatchedException {
		int pass1 = password.length();
		int pass2 = passwordConfirm.length();

		if (pass1 != pass2) {
			throw new UnmatchedException();
		}
		for (int i = 0; i < pass1; i++) {
			if (password.charAt(i) != passwordConfirm.charAt(i))
				throw new UnmatchedException();
		}

	}

	public static boolean comparePasswordsWithReturn(String password, String passwordConfirm) {
		int pass1 = password.length();
		int pass2 = passwordConfirm.length();

		if (pass1 != pass2) {
			return false;
		}
		for (int i = 0; i < pass1; i++) {
			if (password.charAt(i) != passwordConfirm.charAt(i))

				return false;
		}
		return true;
	}

	public static boolean isValidLength(String password) throws LengthException {

		if (password.length() < 6) {
			throw new LengthException();
		}
			return true;	
	}

	public static boolean hasUpperAlpha(String password) throws NoUpperAlphaException {

		String[] split = password.split("");
		for (String s : split) {
			if (s.matches("[A-Z]")) {
				return true;
			}
		}
		throw new NoUpperAlphaException();
	}

	public static boolean hasLowerAlpha(String password) throws NoLowerAlphaException {
		String[] split = password.split("");
		for (String s : split) {
			if (s.matches("[a-z]")) {
				return true;
			}
		}
		throw new NoLowerAlphaException();

	}

	public static boolean hasDigit(String password) throws NoDigitException {
		String[] digits = password.split("");// split password characters
		for (String str : digits) {

			if (str.matches("[0-9]"))
				return true;

		}
		throw new NoDigitException();
	}

	public static boolean hasSpecialChar(String password) throws NoSpecialCharacterException {
		String[] digits = password.split("");// split password characters
		for (String str : digits) {

			if (str.matches("[^\\w]"))// special chaarcters
				return true;
		}

		throw new NoSpecialCharacterException();
	}

	public static boolean NoSameCharInSequence(String password) throws InvalidSequenceException {
		for (int i = 0; i < password.length() - 2; i++) {
			if (password.charAt(i) == password.charAt(i + 1) && password.charAt(i) == password.charAt(i + 2)) {
				throw new InvalidSequenceException();
			}
		}
		return true;
	}

	public static boolean hasBetweenSixAndNineChars(String password) {
		if (password.length() >= 6 && password.length() <= 9)
			return true;
		return false;

	}

	public static boolean isValidPassword(String password) throws LengthException, NoUpperAlphaException,
			NoLowerAlphaException, NoDigitException, NoSpecialCharacterException, InvalidSequenceException {

		if (isValidLength(password)) {
			if (hasUpperAlpha(password) && hasLowerAlpha(password) && hasDigit(password) && hasSpecialChar(password)
					&& NoSameCharInSequence(password)) {

				return true;
			}
		}
		return false;


	}

	public static boolean isWeakPassword(String password) throws WeakPasswordException {
		if (hasBetweenSixAndNineChars(password)) {
			throw new WeakPasswordException();
		}
		return false;
	}

	public static ArrayList<String> getInvalidPasswords(ArrayList<String> passwords) {
		ArrayList<String> status = new ArrayList<>();
		for (String a : passwords) {
			try {
				isValidPassword(a);
			} catch (Exception e) {
				status.add(a + " " + e.getMessage());
			}
		}
		return status;

	}

}