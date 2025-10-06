package com.facebook.ads.redexgen.p284X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.facebook.ads.redexgen.X.XR */
/* loaded from: assets/audience_network.dex */
public final class SurfaceHolderCallbackC5326XR implements InterfaceC4399IL, InterfaceC3936AR, InterfaceC4231FZ, InterfaceC4093DH, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public static String[] A01 = {"nMHZhEZSp5EcTMzj890UQSIKsf7nOssk", "WLzxKTE2vNTMCpqDs", "SfczCGFglH", "X5aT15p3N3rGxVL5g", "GbnJfxrb9aQYK7s9S1Y8QTSWgx7P8ZxV", "tLWa3XxeFvyx8wOT4", "wILb6N7ReXeeP8cmU", "dyBLf42uqj"};
    public final /* synthetic */ C4118Di A00;

    public SurfaceHolderCallbackC5326XR(C4118Di c4118Di) {
        this.A00 = c4118Di;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAZ(String str, long j2, long j3) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0I;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC3936AR) it.next()).AAZ(str, j2, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAa(C3965Au c3965Au) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0I;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            InterfaceC3936AR interfaceC3936AR = (InterfaceC3936AR) it.next();
            String[] strArr = A01;
            if (strArr[1].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A01[4] = "5uZ3F86UAJ67QZD2oUJwcWpEFJTFqeup";
            interfaceC3936AR.AAa(c3965Au);
        }
        this.A00.A06 = null;
        this.A00.A09 = null;
        this.A00.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAb(C3965Au c3965Au) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        this.A00.A09 = c3965Au;
        copyOnWriteArraySet = this.A00.A0I;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC3936AR) it.next()).AAb(c3965Au);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAc(Format format) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        this.A00.A06 = format;
        copyOnWriteArraySet = this.A00.A0I;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC3936AR) it.next()).AAc(format);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAd(int i2) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        this.A00.A01 = i2;
        copyOnWriteArraySet = this.A00.A0I;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC3936AR) it.next()).AAd(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3936AR
    public final void AAe(int i2, long j2, long j3) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0I;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC3936AR) it.next()).AAe(i2, j2, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4231FZ
    public final void AB0(List<C4227FV> list) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        this.A00.A0C = list;
        copyOnWriteArraySet = this.A00.A0K;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4231FZ) it.next()).AB0(list);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ABD(int i2, long j2) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0L;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4399IL) it.next()).ABD(i2, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4093DH
    public final void AC8(Metadata metadata) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0J;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4093DH) it.next()).AC8(metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ACi(Surface surface) {
        Surface surface2;
        CopyOnWriteArraySet copyOnWriteArraySet;
        CopyOnWriteArraySet copyOnWriteArraySet2;
        surface2 = this.A00.A03;
        if (surface2 == surface) {
            copyOnWriteArraySet2 = this.A00.A0M;
            Iterator it = copyOnWriteArraySet2.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        copyOnWriteArraySet = this.A00.A0L;
        Iterator it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            ((InterfaceC4399IL) it2.next()).ACi(surface);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADK(String str, long j2, long j3) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0L;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4399IL) it.next()).ADK(str, j2, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADL(C3965Au c3965Au) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        copyOnWriteArraySet = this.A00.A0L;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4399IL) it.next()).ADL(c3965Au);
        }
        this.A00.A07 = null;
        String[] strArr = A01;
        if (strArr[1].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        A01[0] = "zG8NefRqMKYqbgzRufdCrC4W5rqrDhRZ";
        this.A00.A0A = null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADM(C3965Au c3965Au) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        this.A00.A0A = c3965Au;
        copyOnWriteArraySet = this.A00.A0L;
        Iterator it = copyOnWriteArraySet.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            if (A01[0].charAt(5) == '7') {
                throw new RuntimeException();
            }
            A01[4] = "B3QwduSxUwudXX0SLqqw26pCzLpqq2sU";
            if (hasNext) {
                ((InterfaceC4399IL) it.next()).ADM(c3965Au);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADQ(Format format) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        this.A00.A07 = format;
        copyOnWriteArraySet = this.A00.A0L;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4399IL) it.next()).ADQ(format);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4399IL
    public final void ADV(int i2, int i3, int i4, float f2) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        CopyOnWriteArraySet copyOnWriteArraySet2;
        copyOnWriteArraySet = this.A00.A0M;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4390IC) it.next()).ADV(i2, i3, i4, f2);
        }
        copyOnWriteArraySet2 = this.A00.A0L;
        Iterator it2 = copyOnWriteArraySet2.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            String[] strArr = A01;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[4] = "2vUTxC8fdDWhhRkArIujhTo4qLvFXYNt";
            if (hasNext) {
                ((InterfaceC4399IL) it2.next()).ADV(i2, i3, i4, f2);
            } else {
                return;
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.A00.A0G(new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.A00.A0G(null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.A00.A0G(surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.A00.A0G(null, false);
    }
}
