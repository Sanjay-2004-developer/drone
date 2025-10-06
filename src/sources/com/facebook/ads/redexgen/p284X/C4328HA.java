package com.facebook.ads.redexgen.p284X;

import android.util.SparseArray;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.facebook.ads.redexgen.X.HA */
/* loaded from: assets/audience_network.dex */
public final class C4328HA {
    public static byte[] A08;
    public static String[] A09 = {"tUmPyJA995IehdlgYh1M2HtFJdqk2qFq", "MsgCzq1VVfM7rzT56hJDHksvV5yXe4gF", "4HQ7m4N6DkH9M0uOuKNVPqKigOQvjf6k", "N6cNHUUPL7Fh24xE6qmpU0ogNc5efwpW", "s0cCARPqV4C670oPtvU1gEMcVzhG", "NrezJK25om3nHdODHZffKD7POu79MIOp", "J5KrgCJUtsnBlTAtkJ9UTDt78OFQHXma", "N8WE0W2EMF4cGNiI42Wit4NkXIy23rap"};
    public C4368Ho A00;
    public boolean A01;
    public final SparseArray<String> A02;
    public final C4338HK A03;
    public final HashMap<String, C4327H9> A04;
    public final Cipher A05;
    public final SecretKeySpec A06;
    public final boolean A07;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 50);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A08 = new byte[]{-90, -86, -72, -36, -32, -18, -54, -34, -35, -34, -54, -21, -26, -34, -18, -48, -21, -36, -33, -33, -28, -23, -30, -45, -44, -78, -80, -78, -73, -76, -77, -82, -78, -66, -67, -61, -76, -67, -61, -82, -72, -67, -77, -76, -57, 125, -76, -57, -72};
    }

    static {
        A05();
    }

    public C4328HA(File file, byte[] bArr, boolean z) {
        this.A07 = z;
        if (bArr != null) {
            C4336HI.A03(bArr.length == 16);
            try {
                this.A05 = A03();
                this.A06 = new SecretKeySpec(bArr, A02(0, 3, 51));
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
                throw new IllegalStateException(e2);
            }
        } else {
            C4336HI.A04(!z);
            this.A05 = null;
            this.A06 = null;
        }
        this.A04 = new HashMap<>();
        this.A02 = new SparseArray<>();
        this.A03 = new C4338HK(new File(file, A02(25, 24, 29)));
    }

    public static int A00(SparseArray<String> idToKey) {
        int id;
        int size = idToKey.size();
        if (size == 0) {
            id = 0;
        } else {
            int size2 = size - 1;
            id = idToKey.keyAt(size2) + 1;
        }
        if (id < 0) {
            id = 0;
            while (id < size) {
                int size3 = idToKey.keyAt(id);
                if (id != size3) {
                    break;
                }
                id++;
            }
        }
        return id;
    }

    private C4327H9 A01(String str) {
        int id = A00(this.A02);
        C4327H9 cachedContent = new C4327H9(id, str);
        A06(cachedContent);
        this.A01 = true;
        return cachedContent;
    }

    public static Cipher A03() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int i2 = C4377Hx.A02;
        String A02 = A02(3, 20, 105);
        if (i2 == 18) {
            try {
                return Cipher.getInstance(A02, A02(23, 2, 95));
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance(A02);
    }

    private void A04() throws C4318H0 {
        try {
            try {
                OutputStream outputStream = this.A03.A03();
                C4368Ho c4368Ho = this.A00;
                if (c4368Ho == null) {
                    this.A00 = new C4368Ho(outputStream);
                } else {
                    c4368Ho.A00(outputStream);
                }
                DataOutputStream output = new DataOutputStream(this.A00);
                DataOutputStream dataOutputStream = output;
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(this.A07 ? 1 : 0);
                if (this.A07) {
                    byte[] bArr = new byte[16];
                    new Random().nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.A05.init(1, this.A06, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        DataOutputStream output2 = new DataOutputStream(new CipherOutputStream(this.A00, this.A05));
                        dataOutputStream = output2;
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                        throw new IllegalStateException(e2);
                    }
                }
                dataOutputStream.writeInt(this.A04.size());
                int i2 = 0;
                for (C4327H9 c4327h9 : this.A04.values()) {
                    c4327h9.A0A(dataOutputStream);
                    i2 += c4327h9.A03(2);
                }
                dataOutputStream.writeInt(i2);
                this.A03.A06(dataOutputStream);
                C4377Hx.A0X(null);
            } catch (IOException e3) {
                throw new C4318H0(e3);
            }
        } catch (Throwable th) {
            C4377Hx.A0X(null);
            throw th;
        }
    }

    private void A06(C4327H9 c4327h9) {
        this.A04.put(c4327h9.A03, c4327h9);
        this.A02.put(c4327h9.A02, c4327h9.A03);
    }

    private boolean A07() {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.A03.A04());
            DataInputStream input = new DataInputStream(bufferedInputStream);
            DataInputStream dataInputStream = input;
            int hashCode = dataInputStream.readInt();
            if (hashCode >= 0) {
                if (A09[5].charAt(29) == 'y') {
                    throw new RuntimeException();
                }
                A09[2] = "8D0UmEy2ZnW8UG7osX1W3JX0L9oaaEfw";
                if (hashCode <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.A05 == null) {
                            C4377Hx.A0X(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.A05.init(2, this.A06, new IvParameterSpec(bArr));
                            DataInputStream input2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.A05));
                            dataInputStream = input2;
                        } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                            throw new IllegalStateException(e2);
                        }
                    } else if (this.A07) {
                        this.A01 = true;
                    }
                    int readInt = dataInputStream.readInt();
                    int version = 0;
                    for (int i2 = 0; i2 < readInt; i2++) {
                        C4327H9 A00 = C4327H9.A00(hashCode, dataInputStream);
                        A06(A00);
                        version += A00.A03(hashCode);
                    }
                    int readInt2 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt2 != version || !z) {
                        C4377Hx.A0X(dataInputStream);
                        return false;
                    }
                    C4377Hx.A0X(dataInputStream);
                    return true;
                }
            }
            C4377Hx.A0X(dataInputStream);
            return false;
        } catch (IOException unused) {
            if (0 != 0) {
                C4377Hx.A0X(null);
            }
            return false;
        } catch (Throwable th) {
            if (0 != 0) {
                C4377Hx.A0X(null);
            }
            throw th;
        }
    }

    public final int A08(String str) {
        return A0A(str).A02;
    }

    public final C4327H9 A09(String str) {
        return this.A04.get(str);
    }

    public final C4327H9 A0A(String str) {
        C4327H9 cachedContent = this.A04.get(str);
        return cachedContent == null ? A01(str) : cachedContent;
    }

    public final InterfaceC4330HC A0B(String str) {
        C4327H9 cachedContent = A09(str);
        return cachedContent != null ? cachedContent.A05() : C5175Ux.A04;
    }

    public final String A0C(int i2) {
        return this.A02.get(i2);
    }

    public final Collection<C4327H9> A0D() {
        return this.A04.values();
    }

    public final void A0E() {
        C4336HI.A04(!this.A01);
        if (!A07()) {
            this.A03.A05();
            this.A04.clear();
            this.A02.clear();
        }
    }

    public final void A0F() {
        String[] strArr = new String[this.A04.size()];
        this.A04.keySet().toArray(strArr);
        for (String str : strArr) {
            A0H(str);
        }
    }

    public final void A0G() throws C4318H0 {
        if (!this.A01) {
            return;
        }
        A04();
        this.A01 = false;
    }

    public final void A0H(String str) {
        C4327H9 c4327h9 = this.A04.get(str);
        if (c4327h9 != null && c4327h9.A0C() && !c4327h9.A0D()) {
            this.A04.remove(str);
            this.A02.remove(c4327h9.A02);
            if (A09[7].charAt(6) != '2') {
                throw new RuntimeException();
            }
            A09[7] = "jdWRL72EOrbCMRK3hJiACfcup0he26HP";
            this.A01 = true;
        }
    }

    public final void A0I(String str, C4332HE c4332he) {
        C4327H9 cachedContent = A0A(str);
        if (cachedContent.A0F(c4332he)) {
            this.A01 = true;
        }
    }
}
