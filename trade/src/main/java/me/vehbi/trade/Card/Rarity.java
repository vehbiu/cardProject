package me.vehbi.trade.Card;

public enum Rarity {
    LOW,
    MEDIUM,
    HIGH;

    public String getEnglishRarity() {
        return switch (this) {
            case LOW -> "Not rare";
            case MEDIUM -> "Somewhat rare";
            case HIGH -> "Very rare";
        };
    }
//    public String getColor() {
//        return switch (this) {
//            case LOW -> "green";
//            case MEDIUM -> "blue";
//            case HIGH -> "purple";
//        };
//    }
}
