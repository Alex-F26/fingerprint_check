public class biometrics {
       private static FingerPrint original;

     private static final int maxTries = 3;

    public static FingerPrint loadFingerPrint(String fileName) {
        return new FingerPrint(fileName);
    }

    public static void main(String[] args) {
        original = loadFingerPrint("original.txt");
            
        FingerPrint fp1 = loadFingerPrint("fingerprint1.txt");
        FingerPrint fp2 = loadFingerPrint("fingerprint2.txt");
        FingerPrint fp3 = loadFingerPrint("fingerprint3.txt");

       FingerPrint[] fingerprints = { fp1, fp2, fp3 };

        for (FingerPrint fp : fingerprints) {
            System.out.println(fp.toString());
            fp.getImage();
            System.out.println("Matches original: " + original.equals(fp));
        }
    }
}
