package com.finalproject.travelbooking.util.validation.constants;

public final class ValidationPatterns {

    private ValidationPatterns() {
    }

    public static final int UID_SIZE_MIN = 5;
    public static final int UID_SIZE_MAX = 15;

    public static final int NAME_SIZE_MIN = 2;
    public static final int NAME_SIZE_MAX = 50;

    public static final int USERNAME_SIZE_MIN = 4;
    public static final int USERNAME_SIZE_MAX = 20;

    public static final int CANCELLATION_DATE = 2;

    public static final int MOBILE_SIZE_MIN = 10;
    public static final int MOBILE_SIZE_MAX = 20;

    public static final String UID_PATTERN = "^\\d{" + UID_SIZE_MIN + "," + UID_SIZE_MAX + "}$";

    public static final String MOBILE_PATTERN = "^\\+?[\\d\\s-]{" + MOBILE_SIZE_MIN + "," + MOBILE_SIZE_MAX + "}$";

    public static final String USERNAME_PATTERN = "^[\\w-]{" + USERNAME_SIZE_MIN + "," + USERNAME_SIZE_MAX + "}$";

    public static final String NAME_PATTERN = "^[a-zA-Z\\s-]{" + NAME_SIZE_MIN + "," + NAME_SIZE_MAX + "}$";
}