package com.toolshop.framework;

public final class Config {
    public static final String BASE_URL = System.getProperty("baseUrl", "https://practicesoftwaretesting.com");
    public static final String EMAIL = System.getProperty("email", "customer@practicesoftwaretesting.com");
    public static final String PASSWORD = System.getProperty("password", "welcome01"); // public demo password
    public static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "false"));

    private Config() {
    }
}
