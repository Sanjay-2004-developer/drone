package com.facebook.ads.redexgen.p284X;

import androidx.core.view.InputDeviceCompat;

/* renamed from: com.facebook.ads.redexgen.X.WA */
/* loaded from: assets/audience_network.dex */
public final class C5247WA implements InterfaceC4074Cv {
    public static String[] A06 = {"f3ASEvE0MACuH7PXtcW6SQzpVLuDWBs6", "UAkl7YLcJ73MhJIfOQ7gtBxP58V39hXf", "sKTt9gGYn0qCOxzPnchEZBW", "TIj2tKxLfGdHgu1Q1GnzrxOOh9OPKkUY", "NlS114awdnJt6ePSWIiXVyR", "Ttbg6FQm3oQML", "hnRFaN1D1NI4WPLkXSYbmAvKq8H9o2zk", "6DjXFLFEMVHWeegs6rtlgiLmiwpKRWRw"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final InterfaceC4068Co A04;
    public final C4361Hh A05 = new C4361Hh(32);

    public C5247WA(InterfaceC4068Co interfaceC4068Co) {
        this.A04 = interfaceC4068Co;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4074Cv
    public final void A4P(C4361Hh c4361Hh, boolean z) {
        int i2 = -1;
        if (z) {
            int A0E = c4361Hh.A0E();
            int A062 = c4361Hh.A06();
            String[] strArr = A06;
            String str = strArr[4];
            String str2 = strArr[2];
            int payloadStartOffset = str.length();
            if (payloadStartOffset != str2.length()) {
                throw new RuntimeException();
            }
            A06[5] = "fX8Qw0M3arh1i";
            i2 = A062 + A0E;
        }
        if (this.A03) {
            if (!z) {
                return;
            }
            this.A03 = false;
            c4361Hh.A0Y(i2);
            this.A00 = 0;
        }
        while (c4361Hh.A04() > 0) {
            int payloadStartPosition = this.A00;
            if (payloadStartPosition < 3) {
                if (payloadStartPosition == 0) {
                    int tableId = c4361Hh.A0E();
                    c4361Hh.A0Y(c4361Hh.A06() - 1);
                    if (tableId == 255) {
                        this.A03 = true;
                        return;
                    }
                }
                int tableId2 = c4361Hh.A04();
                int min = Math.min(tableId2, 3 - this.A00);
                c4361Hh.A0c(this.A05.A00, this.A00, min);
                int payloadStartPosition2 = this.A00 + min;
                this.A00 = payloadStartPosition2;
                if (payloadStartPosition2 == 3) {
                    this.A05.A0W(3);
                    this.A05.A0Z(1);
                    int A0E2 = this.A05.A0E();
                    int headerBytesToRead = this.A05.A0E();
                    this.A02 = (A0E2 & 128) != 0;
                    this.A01 = (((A0E2 & 15) << 8) | headerBytesToRead) + 3;
                    int headerBytesToRead2 = this.A05.A05();
                    if (headerBytesToRead2 < this.A01) {
                        byte[] bArr = this.A05.A00;
                        C4361Hh c4361Hh2 = this.A05;
                        int headerBytesToRead3 = this.A01;
                        c4361Hh2.A0W(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(headerBytesToRead3, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.A05.A00, 0, 3);
                    }
                }
            } else {
                int A04 = c4361Hh.A04();
                int headerBytesToRead4 = this.A01;
                int min2 = Math.min(A04, headerBytesToRead4 - this.A00);
                c4361Hh.A0c(this.A05.A00, this.A00, min2);
                int payloadStartPosition3 = this.A00 + min2;
                this.A00 = payloadStartPosition3;
                int bodyBytesToRead = this.A01;
                if (payloadStartPosition3 != bodyBytesToRead) {
                    continue;
                } else {
                    if (this.A02) {
                        if (C4377Hx.A09(this.A05.A00, 0, this.A01, -1) != 0) {
                            this.A03 = true;
                            return;
                        }
                        this.A05.A0W(this.A01 - 4);
                    } else {
                        this.A05.A0W(bodyBytesToRead);
                    }
                    this.A04.A4O(this.A05);
                    this.A00 = 0;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4074Cv
    public final void A8g(C4373Ht c4373Ht, InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        this.A04.A8g(c4373Ht, interfaceC4005Bc, c4073Cu);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4074Cv
    public final void AEv() {
        this.A03 = true;
    }
}
