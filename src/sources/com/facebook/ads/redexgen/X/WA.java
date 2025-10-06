package com.facebook.ads.redexgen.X;

import androidx.core.view.InputDeviceCompat;

/* loaded from: assets/audience_network.dex */
public final class WA implements InterfaceC0679Cv {
    public static String[] A06 = {"f3ASEvE0MACuH7PXtcW6SQzpVLuDWBs6", "UAkl7YLcJ73MhJIfOQ7gtBxP58V39hXf", "sKTt9gGYn0qCOxzPnchEZBW", "TIj2tKxLfGdHgu1Q1GnzrxOOh9OPKkUY", "NlS114awdnJt6ePSWIiXVyR", "Ttbg6FQm3oQML", "hnRFaN1D1NI4WPLkXSYbmAvKq8H9o2zk", "6DjXFLFEMVHWeegs6rtlgiLmiwpKRWRw"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final InterfaceC0673Co A04;
    public final C0788Hh A05 = new C0788Hh(32);

    public WA(InterfaceC0673Co interfaceC0673Co) {
        this.A04 = interfaceC0673Co;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0679Cv
    public final void A4P(C0788Hh c0788Hh, boolean z) {
        int i2 = -1;
        if (z) {
            int A0E = c0788Hh.A0E();
            int A062 = c0788Hh.A06();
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
            c0788Hh.A0Y(i2);
            this.A00 = 0;
        }
        while (c0788Hh.A04() > 0) {
            int payloadStartPosition = this.A00;
            if (payloadStartPosition < 3) {
                if (payloadStartPosition == 0) {
                    int tableId = c0788Hh.A0E();
                    c0788Hh.A0Y(c0788Hh.A06() - 1);
                    if (tableId == 255) {
                        this.A03 = true;
                        return;
                    }
                }
                int tableId2 = c0788Hh.A04();
                int min = Math.min(tableId2, 3 - this.A00);
                c0788Hh.A0c(this.A05.A00, this.A00, min);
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
                        C0788Hh c0788Hh2 = this.A05;
                        int headerBytesToRead3 = this.A01;
                        c0788Hh2.A0W(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(headerBytesToRead3, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.A05.A00, 0, 3);
                    }
                }
            } else {
                int A04 = c0788Hh.A04();
                int headerBytesToRead4 = this.A01;
                int min2 = Math.min(A04, headerBytesToRead4 - this.A00);
                c0788Hh.A0c(this.A05.A00, this.A00, min2);
                int payloadStartPosition3 = this.A00 + min2;
                this.A00 = payloadStartPosition3;
                int bodyBytesToRead = this.A01;
                if (payloadStartPosition3 != bodyBytesToRead) {
                    continue;
                } else {
                    if (this.A02) {
                        if (C0804Hx.A09(this.A05.A00, 0, this.A01, -1) != 0) {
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

    @Override // com.facebook.ads.redexgen.X.InterfaceC0679Cv
    public final void A8g(C0800Ht c0800Ht, InterfaceC0648Bc interfaceC0648Bc, C0678Cu c0678Cu) {
        this.A04.A8g(c0800Ht, interfaceC0648Bc, c0678Cu);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0679Cv
    public final void AEv() {
        this.A03 = true;
    }
}
