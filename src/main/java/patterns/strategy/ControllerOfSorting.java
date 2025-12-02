package patterns.strategy;

enum Speed {
    SLOW, MEDIUM, QUICK;
}

public class ControllerOfSorting {
    public void sort(int[] store, Speed speed) {
        SortingStrategy strategy = null;
        switch (speed) {
            case SLOW:
                strategy = new BubbleSortStrategy();
                break;
            case MEDIUM:
                strategy = new InsertSortStrategy();
                break;
            case QUICK:
                strategy = new QuickSortStrategy();
                break;

            default:
                strategy = new InsertSortStrategy();
        }
        strategy.sort(store);
    }
}
