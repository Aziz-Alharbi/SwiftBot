public class conversions {
    public int OctalConversion(int decimal) {
        return decimal <= 0 ? 0 : Integer.parseInt(Integer.toOctalString(decimal));
    }

    public int DecimalConversion(String qr) {
        if (qr == null || !qr.matches("[0-9A-Fa-f]{1,2}")) return 0;
        return Integer.parseInt(qr, 16);
    }

    public String BinaryConversion(int decimal) {
        return decimal <= 0 ? "0" : Integer.toBinaryString(decimal);
    }
}
