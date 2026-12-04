//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main() {
    String[] names = {"홍길동", "김철수", "이영희", "박민수", "최지우"};
    int[] scores;

    scores = readData(names);

    printStudentScores(names, scores);

    double avg = calculateAverage(scores);
    System.out.printf("\n전체 평균 점수: %.2f\n", avg);

    int maxIdx = getMaxScoreIndex(scores);
    System.out.println("최고 점수: " + scores[maxIdx] +
            " (" + names[maxIdx] + ")");
}

int[] readData(String[] names) {
    Scanner keyboard = new Scanner(System.in);
    int[] scores = new int[names.length];

    for (int i = 0; i < names.length; i++) {
        System.out.printf("%s 학생의 점수 입력 : ", names[i]);
        scores[i] = keyboard.nextInt();
    }

    return scores;
}

void printStudentScores(String[] names, int[] scores) {
    for (int i = 0; i < names.length; i++) {
        System.out.printf("%s 학생의 점수 : %d\n", names[i], scores[i]);
    }
}

double calculateAverage(int[] scores) {
    int sum = 0;

    for (int i = 0; i < scores.length; i++) {
        sum = sum + scores[i];
    }

    return (double) sum / scores.length;
}

int getMaxScoreIndex(int[] scores) {
    int maxIdx = 0;

    for (int i = 1; i < scores.length; i++) {
        if (scores[i] > scores[maxIdx]) {
            maxIdx = i;
        }
    }

    return maxIdx;
}
