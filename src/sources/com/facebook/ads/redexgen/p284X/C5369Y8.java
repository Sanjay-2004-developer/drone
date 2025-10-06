package com.facebook.ads.redexgen.p284X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Y8 */
/* loaded from: assets/audience_network.dex */
public final class C5369Y8 extends AbstractC37667f {
    public static byte[] A00;
    public static String[] A01 = {"jrDlnlrK", "iy84zN2ZyMyHjuWhjHotEPEqpiKyPe89", "dhX4OOJDnXlCZP9pL8vYTq2cDSC1Ep0f", "V5wGJKV", "mjidYuf4", "f2fONlBHJxOBrlG7qLTpq6ivaaiBfV2e", "tNB7OhzIAdgb5rZvvS5ZVqcHEeMF5GsI", "2zYeFugNugInNaPrLN78SJaAZY8hyaCl"};
    public static final C37607Z A02;
    public static final C37607Z A03;
    public static final C37607Z A04;
    public static final C37607Z A05;
    public static final C37607Z A06;
    public static final C37607Z A07;
    public static final C37607Z A08;
    public static final C37607Z A09;
    public static final C37607Z A0A;
    public static final C37607Z[] A0B;
    public static final String A0C;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 42);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-102, -73, -102, -71, -92, -87, -81, -96, -94, -96, -83, -22, -35, -39, -28, -93, -107, -100, -107, -109, -92, 112, 122, 112, -106, -94, -97, -99, 112, -75, -58, -75, -66, -60, -61, 112, -89, -104, -107, -94, -107, 112, -11, -25, -18, -25, -27, -10, -62, 5, 17, 23, 16, 22, -54, -52, -53, -62, -24, -12, -15, -17, -62, 7, 24, 7, 16, 22, 21, -49, -64, -45, -49, -95, -110, -91, -95, 109, -99, -97, -106, -102, -114, -97, -90, 109, -104, -110, -90, -19, -34, -15, -19, -71, -21, -34, -33, -34, -21, -34, -25, -36, -34, -20, -71, 13, 8, 4, -2, 7, 12, -71, -24, -25, -71, -18, -23, -35, -38, -19, -34, -71, -36, -38, -20, -36, -38, -35, -34, -71, -24, -25, -71, -35, -34, -27, -34, -19, -34, -71, -21, -34, -20, -19, -21, -30, -36, -19, -17, 2, 2, -13, -5, -2, 2, -85, -88, -69, -88, -82, -65, -82, -73, -67, -88, -78, -83, -4, 13, -4, 5, 11, 10, -77, -75, -84, -78, -75, -84, -73, -68, -80, -94, -80, -80, -90, -84, -85, -100, -90, -95, -90, -104, -90, -90, -100, -94, -95, -110, -89, -100, -96, -104, -43, -54, -50, -58, -96, -101, -105, -111, -102, -117, -107, -112, -32, -27, -36, -47};
    }

    static {
        A04();
        C37607Z c37607z = new C37607Z(0, A00(Opcodes.IF_ICMPEQ, 8, 31), A00(73, 16, 35));
        A04 = c37607z;
        C37607Z c37607z2 = new C37607Z(1, A00(207, 8, 2), A00(89, 59, 111));
        A09 = c37607z2;
        String A002 = A00(Opcodes.LRETURN, 8, 25);
        String A003 = A00(4, 7, 49);
        C37607Z c37607z3 = new C37607Z(2, A002, A003);
        A05 = c37607z3;
        String A004 = A00(215, 4, 66);
        String A005 = A00(69, 4, 81);
        C37607Z c37607z4 = new C37607Z(3, A004, A005);
        A0A = c37607z4;
        String A006 = A00(203, 4, 55);
        String A007 = A00(11, 4, 110);
        C37607Z c37607z5 = new C37607Z(4, A006, A007);
        A08 = c37607z5;
        C37607Z c37607z6 = new C37607Z(5, A00(Opcodes.ATHROW, 12, 9), A007);
        A07 = c37607z6;
        C37607Z c37607z7 = new C37607Z(6, A00(Opcodes.PUTFIELD, 10, 19), A005);
        A06 = c37607z7;
        C37607Z c37607z8 = new C37607Z(7, A00(155, 4, 29), A005);
        A03 = c37607z8;
        C37607Z c37607z9 = new C37607Z(8, A00(Opcodes.LCMP, 7, 100), A003);
        A02 = c37607z9;
        C37607Z[] c37607zArr = {c37607z, c37607z2, c37607z3, c37607z4, c37607z5, c37607z6, c37607z7, c37607z8, c37607z9};
        A0B = c37607zArr;
        A0C = AbstractC37667f.A02(A00(Opcodes.GOTO, 6, 109), c37607zArr);
    }

    public C5369Y8(C37627b c37627b) {
        super(c37627b);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC37667f
    public final String A06() {
        return A00(Opcodes.GOTO, 6, 109);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC37667f
    public final C37607Z[] A0A() {
        return A0B;
    }

    public final Cursor A0B() {
        return A05().rawQuery(A00(42, 27, 120), null);
    }

    public final Cursor A0C() {
        return A05().rawQuery(A0C, null);
    }

    public final Cursor A0D(String str) {
        return A05().rawQuery(A00(15, 27, 38) + A04.A01 + A00(0, 4, 80), new String[]{str});
    }

    public final String A0E(String str, int i2, String str2, double d2, double d3, String str3, Map<String, String> map) throws SQLiteException {
        String uuid = UUID.randomUUID().toString();
        ContentValues contentValues = new ContentValues(9);
        String eventId = A04.A01;
        contentValues.put(eventId, uuid);
        String eventId2 = A09.A01;
        contentValues.put(eventId2, str);
        contentValues.put(A05.A01, Integer.valueOf(i2));
        String eventId3 = A0A.A01;
        contentValues.put(eventId3, str2);
        contentValues.put(A08.A01, Double.valueOf(d2));
        contentValues.put(A07.A01, Double.valueOf(d3));
        String eventId4 = A06.A01;
        contentValues.put(eventId4, str3);
        String str4 = A03.A01;
        String eventId5 = map != null ? new JSONObject(map).toString() : null;
        contentValues.put(str4, eventId5);
        if (A01[2].charAt(6) == '9') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "s3YvQaCKhotLBtEqHITMzm2bHxiojI5j";
        strArr[5] = "6LuOsEhvTekWWK5Zi4EuC4VUkJbxKkeL";
        contentValues.put(A02.A01, (Integer) 0);
        SQLiteDatabase A052 = A05();
        String eventId6 = A00(Opcodes.GOTO, 6, 109);
        A052.insertOrThrow(eventId6, null, contentValues);
        return uuid;
    }

    public final boolean A0F(String str) {
        return A05().delete(A00(Opcodes.GOTO, 6, 109), new StringBuilder().append(A04.A01).append(A00(0, 4, 80)).toString(), new String[]{str}) > 0;
    }
}
