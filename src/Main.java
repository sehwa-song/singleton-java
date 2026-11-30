public class Main {
    public static void main(String[] args) {
        Singleton first = Singleton.getInstance();
        Singleton second = Singleton.getInstance();

        boolean sameInstance = first == second;
        System.out.println("Same instance: " + sameInstance);
        System.out.println("Initial first count: " + first.getCount());
        System.out.println("Initial second count: " + second.getCount());

        first.increment();

        int firstCount = first.getCount();
        int secondCount = second.getCount();
        boolean sharedState = firstCount == secondCount;

        System.out.println("First count after increment: " + firstCount);
        System.out.println("Second count after increment: " + secondCount);
        System.out.println("Shared state: " + sharedState);

        if (!sameInstance || !sharedState) {
            throw new IllegalStateException("Singleton 인스턴스 또는 상태 공유 검증에 실패했습니다.");
        }
    }
}
