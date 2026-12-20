import java.io.IOException;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        ReadFiles.fileContains("lorem.txt", "cat");

        ReadFiles.countLines("grades.txt");
        ReadFiles.countTokens("lorem.txt");
        ReadFiles.countTokensLongerThan("lorem.txt", 3);

        ReadFiles.printRecords("grades.txt");

        ReadFiles.readScores("grades.txt");
        ReadFiles.passing("grades.txt",80);
        ReadFiles.receiptTotal("microcenter_receipt.txt");
        ReadFiles.deadParts("bench_test.txt", "motor");
    }

  


}