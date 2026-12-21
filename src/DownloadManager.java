public class DownloadManager {
    private final CircularArrayQueue<Download> queue = new CircularArrayQueue<>();
    private int pendingMb;

    public void add(Download download) {
        if (download == null) throw new IllegalArgumentException("İndirme boş olamaz.");
        int updated = Math.addExact(pendingMb, download.getSizeMb());
        queue.enqueue(download);
        pendingMb = updated;
    }
    public void processNext() {
        if (queue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        Download download = queue.dequeue();
        pendingMb -= download.getSizeMb();
        System.out.println(download.getFileName() + " indirildi (" + download.getSizeMb() + " MB)");
    }
    public int getPendingMb() { return pendingMb; }
    public void printState() {
        System.out.println("Kuyruk: " + queue + " | size=" + queue.size() + " | capacity=" + queue.capacity()
                + " | Bekleyen: " + pendingMb + " MB");
        System.out.println("TRACE " + queue.debugState());
    }
}
