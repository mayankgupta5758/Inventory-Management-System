import java.util.Queue;

interface ValuationStrategy {
    double calc(Queue<ForFIFO> q, double price);
}
