public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Arda Akbaba | 250053425");
        System.out.println("=== Tarayıcı ===");
        BrowserHistory history = new BrowserHistory("https://home.test");
        history.printState();
        for (String url : new String[]{"https://news.test", "https://books.test", "https://music.test", "https://games.test"}) {
            history.visit(url);
            history.printState();
        }
        history.back(); history.printState();
        history.back(); history.printState();
        history.forward(); history.printState();
        history.visit("https://school.test"); history.printState();
        while (history.back()) history.printState();
        System.out.println("Daha geri gidilemiyor."); history.printState();
        try { history.visit("http://invalid.test"); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
        history.printState();

        System.out.println("=== İndirmeler ===");
        DownloadManager manager = new DownloadManager();
        Download[] downloads = {
            new Download("A-arsiv.zip", 12), new Download("B-belge.pdf", 5),
            new Download("C-cizim.png", 7), new Download("D-ders.pdf", 9),
            new Download("E-egitim.mp4", 25), new Download("F-foto.jpg", 3),
            new Download("G-grafik.svg", 2), new Download("H-harita.pdf", 8),
            new Download("I-icerik.txt", 1)
        };
        for (int index = 0; index < 6; index++) {
            System.out.println("Ekle: " + downloads[index].getFileName());
            manager.add(downloads[index]); manager.printState();
        }
        for (int index = 0; index < 3; index++) {
            manager.processNext(); manager.printState();
        }
        for (int index = 6; index < downloads.length; index++) {
            System.out.println("Ekle: " + downloads[index].getFileName());
            manager.add(downloads[index]); manager.printState();
        }
        for (int index = 0; index < 6; index++) {
            manager.processNext(); manager.printState();
        }
        manager.processNext(); manager.printState();
    }
}
