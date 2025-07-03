package fish.payara.qube;

public record StatResponse(int correctAnswers, int currentStreak, int hintsUsed, int currentIndex) {
}
