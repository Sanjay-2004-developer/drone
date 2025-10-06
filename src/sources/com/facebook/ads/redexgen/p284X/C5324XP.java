package com.facebook.ads.redexgen.p284X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.analytics.AnalyticsCollector;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.facebook.ads.redexgen.X.XP */
/* loaded from: assets/audience_network.dex */
public final class C5324XP implements InterfaceC38919i, InterfaceC4093DH, InterfaceC3936AR, InterfaceC4399IL, InterfaceC4184Em, InterfaceC4288GW, InterfaceC3979B8 {
    public static String[] A05 = {"3ui7943oJKQ0earBMheCpqpPzXrDt0u1", "Y87VavrouiKi9z", "P6cMiRGLac5hfjC0tRGIGRLUUUjxE7XX", "Gp12Iojej9PCs1Iei8EmhswJ2d7MPPra", "iPLJe15l61uvnh9YTjVALhylcUuC36cq", "JkCpp1uc3ZLfv8H0X3nexU5u26UQU15j", "bG94g9DZx4SnKjROolD8g6Osz0P9GRGH", "l5hRkIxgm3MuCDpPoC4K2VrrhVSesDup"};
    public InterfaceC38969n A00;
    public final InterfaceC4339HL A03;
    public final CopyOnWriteArraySet<InterfaceC3913A4> A04 = new CopyOnWriteArraySet<>();
    public final C3910A1 A02 = new C3910A1();
    public final C39079y A01 = new C39079y();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C3912A3 A04(int i2, C4168EW c4168ew) {
        C4336HI.A01(this.A00);
        long A5O = this.A03.A5O();
        AbstractC39089z A6Z = this.A00.A6Z();
        return new C3912A3(A5O, A6Z, i2, c4168ew, i2 == this.A00.A6a() ? (c4168ew == null || !c4168ew.A01()) ? this.A00.A6S() : (this.A00.A6U() == c4168ew.A00 && this.A00.A6V() == c4168ew.A01) ? this.A00.A6X() : 0L : (i2 >= A6Z.A01() || (c4168ew != null && c4168ew.A01())) ? 0L : A6Z.A0B(i2, this.A01).A00(), this.A00.A6X(), this.A00.A67() - this.A00.A6S());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4288GW
    public final void AAh(int i2, long j2, long j3) {
        A01();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public C5324XP(InterfaceC38969n interfaceC38969n, InterfaceC4339HL interfaceC4339HL) {
        this.A00 = interfaceC38969n;
        this.A03 = (InterfaceC4339HL) C4336HI.A01(interfaceC4339HL);
    }

    private C3912A3 A00() {
        return A05(this.A02.A03());
    }

    private C3912A3 A01() {
        return A05(this.A02.A04());
    }

    private C3912A3 A02() {
        return A05(this.A02.A05());
    }

    private C3912A3 A03() {
        return A05(this.A02.A06());
    }

    private C3912A3 A05(C3911A2 c3911a2) {
        if (c3911a2 == null) {
            Object A01 = C4336HI.A01(this.A00);
            String[] strArr = A05;
            if (strArr[5].charAt(24) != strArr[3].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "It2FvVQ6GuD0QkNXfVFrE8OCooaDSMpJ";
            strArr2[2] = "a2HOGJm5UwCLA4g7R7QNf278R1ClTDAB";
            int A6a = ((InterfaceC38969n) A01).A6a();
            return A04(A6a, this.A02.A07(A6a));
        }
        return A04(c3911a2.A00, c3911a2.A01);
    }

    public final void A06() {
        if (!this.A02.A0F()) {
            C3912A3 A02 = A02();
            C3910A1 c3910a1 = this.A02;
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "qsPEDs7YPcMFbl4XVvGjNAFSUVJ30e5d";
            strArr[2] = "wNEtz3pAWSMGqURdz3XYnwNQJEjBbTAW";
            c3910a1.A09();
            Iterator<InterfaceC3913A4> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(A02);
            }
        }
    }

    public final void A07() {
        ArrayList arrayList;
        arrayList = this.A02.A05;
        List<AnalyticsCollector.WindowAndMediaPeriodId> activeMediaPeriods = new ArrayList<>(arrayList);
        Iterator<AnalyticsCollector.WindowAndMediaPeriodId> it = activeMediaPeriods.iterator();
        while (it.hasNext()) {
            C3911A2 c3911a2 = (C3911A2) it.next();
            AC5(c3911a2.A00, c3911a2.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAZ(String str, long j2, long j3) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(A03, 1, str, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAa(C3965Au c3965Au) {
        C3912A3 A00 = A00();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(A00, 1, c3965Au);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAb(C3965Au c3965Au) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(A02, 1, c3965Au);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAc(Format format) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(A03, 1, format);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAd(int i2) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(A03, i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAe(int i2, long j2, long j3) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioUnderrun(A03, i2, j2, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void AB8(int i2, C4168EW c4168ew, C4183El c4183El) {
        C3912A3 A04 = A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            A05[7] = "A4QXCUmAUOBVX64TvaZ46B5z8oAUnNZh";
            if (hasNext) {
                it.next().onDownstreamFormatChanged(A04, c4183El);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3979B8
    public final void AB9() {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysLoaded(A03);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3979B8
    public final void ABA() {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "H8nHlV26gM4XBGJAm7WOVvtwu96ZUK2X";
            strArr[2] = "PAYN32B5Yp2dRtm6BiBsWpdjvopWw5ut";
            if (hasNext) {
                it.next().onDrmKeysRemoved(A03);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3979B8
    public final void ABB() {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysRestored(A03);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3979B8
    public final void ABC(Exception exc) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(A03, exc);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ABD(int i2, long j2) {
        C3912A3 A00 = A00();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(A00, i2, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void ABo(int i2, C4168EW c4168ew, C4182Ek c4182Ek, C4183El c4183El) {
        A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void ABq(int i2, C4168EW c4168ew, C4182Ek c4182Ek, C4183El c4183El) {
        A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[0] = "U0y5Da5mII5YR5LLA1Yw3vUoz2XQzjRa";
            strArr[6] = "AsACfu1w80VTJMOzwO3g8Y2nz7gc0iIE";
            if (!hasNext) {
                return;
            } else {
                it.next();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void ABt(int i2, C4168EW c4168ew, C4182Ek c4182Ek, C4183El c4183El, IOException iOException, boolean z) {
        C3912A3 A04 = A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(A04, c4182Ek, c4183El, iOException, z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void ABv(int i2, C4168EW c4168ew, C4182Ek c4182Ek, C4183El c4183El) {
        A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ABx(boolean z) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadingChanged(A02, z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void AC4(int i2, C4168EW c4168ew) {
        this.A02.A0B(i2, c4168ew);
        C3912A3 A04 = A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(A04);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void AC5(int i2, C4168EW c4168ew) {
        this.A02.A0C(i2, c4168ew);
        C3912A3 A04 = A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodReleased(A04);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4093DH
    public final void AC8(Metadata metadata) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(A02, metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ACO(C38889f c38889f) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            InterfaceC3913A4 next = it.next();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[5] = "tyr0dpEvlbVKV2bQNXg9NMaK2xy6BoSW";
            strArr[3] = "0QT1knH3BDrt7WSXrhNoOdrd2qYVbD8e";
            next.onPlaybackParametersChanged(A02, c38889f);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ACQ(C38689K c38689k) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPlayerError(A02, c38689k);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ACS(boolean z, int i2) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[0].charAt(24) != strArr[6].charAt(24)) {
                throw new RuntimeException();
            }
            A05[1] = "LXJ0q";
            if (!hasNext) {
                return;
            }
            InterfaceC3913A4 next = it.next();
            String[] strArr2 = A05;
            if (strArr2[4].charAt(29) != strArr2[2].charAt(29)) {
                String[] strArr3 = A05;
                strArr3[5] = "X7wD26nry5cKRUDoaHEW6GIg2BkBQsxF";
                strArr3[3] = "mBKm4QAdZAalWFRu5fZgU4pH2nbenvRU";
                next.onPlayerStateChanged(A02, z, i2);
            } else {
                String[] strArr4 = A05;
                strArr4[5] = "Z6EwV7KsnuzYN7ajnraaFM2k28xO4kcl";
                strArr4[3] = "L2gfOX15V0Xhx6fkmzEhPGDX2RpQhPed";
                next.onPlayerStateChanged(A02, z, i2);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ACU(int i2) {
        this.A02.A0A(i2);
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(A02, i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4184Em
    public final void ACe(int i2, C4168EW c4168ew) {
        this.A02.A0D(i2, c4168ew);
        C3912A3 A04 = A04(i2, c4168ew);
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(A04);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ACi(Surface surface) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onRenderedFirstFrame(A03, surface);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ACt() {
        if (this.A02.A0F()) {
            this.A02.A08();
            C3912A3 A02 = A02();
            Iterator<InterfaceC3913A4> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(A02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void AD9(AbstractC39089z abstractC39089z, Object obj, int i2) {
        this.A02.A0E(abstractC39089z);
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(A02, i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC38919i
    public final void ADC(TrackGroupArray trackGroupArray, C4281GP c4281gp) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(A02, trackGroupArray, c4281gp);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADK(String str, long j2, long j3) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(A03, 2, str, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADL(C3965Au c3965Au) {
        C3912A3 A00 = A00();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(A00, 2, c3965Au);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADM(C3965Au c3965Au) {
        C3912A3 A02 = A02();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(A02, 2, c3965Au);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADQ(Format format) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(A03, 2, format);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADV(int i2, int i3, int i4, float f2) {
        C3912A3 A03 = A03();
        Iterator<InterfaceC3913A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(A03, i2, i3, i4, f2);
        }
    }
}
