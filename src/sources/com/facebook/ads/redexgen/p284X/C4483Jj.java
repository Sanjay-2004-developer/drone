package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.Jj */
/* loaded from: assets/audience_network.dex */
public final class C4483Jj {
    public static byte[] A07;
    public static final ThreadFactoryC4593LY A08;
    public static final Executor A09;
    public static final AtomicReference<InterfaceC4487Jn> A0A;
    public long A00;
    public InterfaceC4482Ji A01;
    public Map<String, String> A02;
    public final C34482G A03;
    public final C5371YA A04;
    public final C4484Jk A05;
    public final String A06;

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 80);
        }
        return new String(copyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{62, 50, 62, Base64.padSymbol, 62, 110, 104, 62, 122, 105, 107, 119, 117, 78, 65, 68, 72, 67, 89, 82, 95, 72, 92, 88, 72, 94, 89, 82, 68, 73, 98, 88, 11, 121, 101, 17, 11, 100, 101, 10, 108, 99, 102, 102, 10, 88, 79, 73, 79, 67, 92, 79, 78, 20, 53, 122, 28, 51, 54, 54, 122, Utf8.REPLACEMENT_BYTE, 40, 40, 53, 40, 122, 57, 53, 62, Utf8.REPLACEMENT_BYTE, 122, 1, Byte.MAX_VALUE, 41, 7, 122, Byte.MAX_VALUE, 41, 15, 13, 6, 13, 26, 1, 11, 81, 90, 75, 72, 80, 77, 84, 40, 41, 0, 47, 42, 42, 14, 41, 41, 45};
    }

    static {
        A0A();
        ThreadFactoryC4593LY threadFactoryC4593LY = new ThreadFactoryC4593LY();
        A08 = threadFactoryC4593LY;
        A09 = Executors.newCachedThreadPool(threadFactoryC4593LY);
        A0A = new AtomicReference<>();
    }

    public C4483Jj(C5371YA c5371ya) {
        this(c5371ya, C34492H.A00(c5371ya.A01()));
    }

    public C4483Jj(C5371YA c5371ya, C34482G c34482g) {
        this.A00 = -1L;
        this.A04 = c5371ya;
        this.A05 = C4484Jk.A00();
        this.A06 = C4488Jo.A01(c5371ya);
        this.A03 = c34482g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C5125U9 A02(long j2, C4480Jg c4480Jg) {
        return new C5125U9(this, c4480Jg, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        C5371YA c5371ya = this.A04;
        if (c5371ya == null || !C4930Qz.A0A(c5371ya)) {
            return;
        }
        C37857y c37857y = new C37857y(A05(8, 5, 107));
        c37857y.A03(1);
        this.A04.A07().A9M(A05(86, 7, 111), C37847x.A1w, c37857y);
    }

    private void A0B(int i2, String str) {
        String A05 = A05(37, 16, 122);
        String A052 = A05(0, 8, 90);
        String A053 = A05(93, 10, 22);
        C4468JU.A05(A053, A05, A052);
        C4468JU.A04(A053, String.format(Locale.US, A05(53, 26, 10), Integer.valueOf(i2), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(C4455JG c4455jg) {
        InterfaceC4482Ji interfaceC4482Ji = this.A01;
        if (interfaceC4482Ji != null) {
            interfaceC4482Ji.ABH(c4455jg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(C4455JG c4455jg) {
        ExecutorC4584LP.A00(new C5123U7(this, c4455jg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(C5122U6 c5122u6) {
        InterfaceC4482Ji interfaceC4482Ji = this.A01;
        if (interfaceC4482Ji != null) {
            interfaceC4482Ji.AD5(c5122u6);
        }
    }

    private void A0L(C5122U6 c5122u6) {
        InterfaceC37597Y syncModule;
        ExecutorC4584LP.A00(new C5124U8(this, c5122u6));
        if (C4403IP.A22(this.A04) && (syncModule = this.A04.A05()) != null) {
            syncModule.A5i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(String str, long j2, C4480Jg c4480Jg) {
        String str2;
        try {
            try {
                C4486Jm A06 = this.A05.A06(this.A04, str, j2);
                C38028F A00 = A06.A00();
                if (A00 != null) {
                    C4403IP.A0Q(this.A04).A2S(A00.A09());
                    this.A04.A07().AA1();
                    this.A03.A0N(A00.A06());
                    C4479Jf.A05(A00.A05().A0B(), c4480Jg);
                    C4604Lj.A01(this.A04, A09, A00);
                    C37857y c37857y = new C37857y(A05(30, 7, 123) + C4554Kv.A02());
                    c37857y.A04(1);
                    c37857y.A08(false);
                    this.A04.A07().A9q(A05(79, 7, 56), C37847x.A1W, c37857y);
                }
                switch (C4481Jh.A00[A06.A01().ordinal()]) {
                    case 1:
                        C5122U6 c5122u6 = (C5122U6) A06;
                        if (A00 != null) {
                            if (A00.A05().A0E()) {
                                C4479Jf.A07(str, c4480Jg);
                            }
                            Map<String, String> map = this.A02;
                            if (map != null) {
                                str2 = map.get(A05(13, 17, 93));
                            } else {
                                str2 = null;
                            }
                            if (!TextUtils.isEmpty(A06.A02()) && !TextUtils.isEmpty(str2)) {
                                this.A04.A02().AEl(this.A04, str2, A06.A02());
                            }
                        }
                        this.A04.A0E().A2s(C4581LM.A01(this.A00));
                        A0L(c5122u6);
                        break;
                    case 2:
                        C5121U5 c5121u5 = (C5121U5) A06;
                        String A04 = c5121u5.A04();
                        AdErrorType adErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c5121u5.A03(), AdErrorType.ERROR_MESSAGE);
                        A0B(c5121u5.A03(), A04);
                        if (A04 == null) {
                            A04 = str;
                        }
                        this.A04.A0E().A2r(C4581LM.A01(this.A00), adErrorTypeFromCode.getErrorCode(), A04, adErrorTypeFromCode.isPublicError());
                        A0D(C4455JG.A01(adErrorTypeFromCode, A04));
                        break;
                    default:
                        AdErrorType adErrorType = AdErrorType.UNKNOWN_RESPONSE;
                        this.A04.A0E().A2r(C4581LM.A01(this.A00), adErrorType.getErrorCode(), str, adErrorType.isPublicError());
                        A0D(C4455JG.A01(adErrorType, str));
                        break;
                }
            } catch (Exception e2) {
                e = e2;
                String message = e.getMessage();
                AdErrorType adErrorType2 = AdErrorType.PARSER_FAILURE;
                this.A04.A0E().A2r(C4581LM.A01(this.A00), adErrorType2.getErrorCode(), message, adErrorType2.isPublicError());
                A0D(C4455JG.A01(adErrorType2, message));
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0N(String str, long j2, C4480Jg c4480Jg) {
        A09.execute(new C5126UA(this, str, j2, c4480Jg));
    }

    public final void A0O(C4480Jg c4480Jg) {
        this.A00 = System.currentTimeMillis();
        C379386.A0B(this.A04);
        InterfaceC4487Jn provider = A0A.get();
        if (provider != null) {
            A0N(provider.provide(c4480Jg), 10L, c4480Jg);
            return;
        }
        if (C4479Jf.A08(c4480Jg)) {
            ExecutorC4595La.A06.execute(new C5128UC(this));
            String A02 = C4479Jf.A02(c4480Jg);
            if (A02 != null) {
                this.A04.A0E().AG8();
                A0N(A02, 0L, c4480Jg);
                return;
            } else {
                AdErrorType error = AdErrorType.LOAD_TOO_FREQUENTLY;
                this.A04.A0E().A2r(C4581LM.A01(this.A00), error.getErrorCode(), error.getDefaultErrorMessage(), error.isPublicError());
                A0D(C4455JG.A01(error, null));
                return;
            }
        }
        A09.execute(new C5127UB(this, c4480Jg));
    }

    public final void A0P(InterfaceC4482Ji interfaceC4482Ji) {
        this.A01 = interfaceC4482Ji;
    }
}
