import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

public class AccountReceiptFileUtilities {
     public static String getReceiptFilename(int acctNum) {
        return "Account_" + acctNum + "_receipts.dat";
    }

    public static void appendReceipt(int accountNumber, TransactionReceipt receipt) throws IOException {
        String filename = getReceiptFilename(accountNumber);
        try (RandomAccessFile raf = new RandomAccessFile(filename, "rw")) {
            raf.seek(raf.length());
            receipt.writeToRAF(raf);
        }
    }

    public static TransactionReceipt readReceiptAt(int accountNumber, int index) throws IOException {
        String filename = getReceiptFilename(accountNumber);
        File f = new File(filename);
        if (!f.exists()) throw new FileNotFoundException(filename);
        try (RandomAccessFile raf = new RandomAccessFile(f, "r")) {
            long len = raf.length();
            int num = (int) (len / TransactionReceipt.RECORD_SIZE);
            if (index < 0 || index >= num) throw new IndexOutOfBoundsException("Receipt index");
            raf.seek((long) index * TransactionReceipt.RECORD_SIZE);
            TransactionReceipt r = new TransactionReceipt();
            r.readFromRAF(raf);
            return r;
        }
    }

    public static List<TransactionReceipt> getAllReceipts(int accountNumber) throws IOException {
        String filename = getReceiptFilename(accountNumber);
        List<TransactionReceipt> list = new ArrayList<>();
        File f = new File(filename);
        if (!f.exists()) return list;
        try (RandomAccessFile raf = new RandomAccessFile(f, "r")) {
            long len = raf.length();
            int num = (int) (len / TransactionReceipt.RECORD_SIZE);
            for (int i = 0; i < num; i++) {
                raf.seek((long) i * TransactionReceipt.RECORD_SIZE);
                TransactionReceipt r = new TransactionReceipt();
                r.readFromRAF(raf);
                list.add(r);
            }
        }
        return list;
    }
}
