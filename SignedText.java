public class SignedText {
    private String firstName;
    private String lastName;
    public SignedText(String fName, String lName) {
        firstName = fName;
        lastName = lName;
    }
    public String getSignature() {
        if (firstName.length() == 0) return lastName;
        return firstName.substring(0, 1) + "-" + lastName;
    }
    public String addSignature(String toSign) {
        String signature = getSignature();

        if (toSign.startsWith(signature)) {
            return toSign.substring(signature.length()) + signature;
        }
        if (toSign.endsWith(signature)) {
            return toSign;
        }
        return toSign + signature;
    }
}
