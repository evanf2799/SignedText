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
        if (toSign.indexOf(getSignature()) != -1) {
            if (toSign.indexOf(getSignature()) == toSign.length() - getSignature().length()) {
                return toSign;
            }
        }
    }
}
