package sg.bigo.ads.common.p467h;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.ironsource.sdk.constants.C7198a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9119d;

/* renamed from: sg.bigo.ads.common.h.a */
/* loaded from: classes4.dex */
public final class C9069a {

    /* renamed from: a */
    public final List<WeakReference<InterfaceC9073e>> f26291a = new ArrayList();

    /* renamed from: b */
    private final ImageView f26292b;

    public C9069a(ImageView imageView) {
        this.f26292b = imageView;
        imageView.setAdjustViewBounds(true);
    }

    /* renamed from: a */
    private void m30477a(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            ImageView imageView = this.f26292b;
            imageView.setImageDrawable(C9116a.m30691a(imageView.getContext(), parseInt));
        } catch (NumberFormatException unused) {
        }
    }

    /* renamed from: b */
    private void m30478b(final String str) {
        final WeakReference weakReference = new WeakReference(this.f26292b);
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.common.h.a.3
            @Override // java.lang.Runnable
            public final void run() {
                final Bitmap m30720a = C9119d.m30720a(str);
                if (m30720a == null) {
                    return;
                }
                C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.common.h.a.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView = (ImageView) weakReference.get();
                        if (imageView != null) {
                            imageView.setImageBitmap(m30720a);
                        }
                    }
                });
            }
        });
    }

    /* renamed from: b */
    private void m30479b(final String str, final boolean z) {
        final WeakReference weakReference = new WeakReference(this.f26292b);
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.common.h.a.1
            @Override // java.lang.Runnable
            public final void run() {
                final C9069a c9069a = C9069a.this;
                String str2 = str;
                boolean z2 = z;
                final WeakReference weakReference2 = weakReference;
                C9071c.m30485a(str2, z2, new InterfaceC9073e() { // from class: sg.bigo.ads.common.h.a.2
                    @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                    /* renamed from: a */
                    public final void mo29500a(int i2, String str3, String str4) {
                        Iterator<WeakReference<InterfaceC9073e>> it = C9069a.this.f26291a.iterator();
                        while (it.hasNext()) {
                            InterfaceC9073e interfaceC9073e = it.next().get();
                            if (interfaceC9073e != null) {
                                interfaceC9073e.mo29500a(i2, str3, str4);
                            }
                        }
                    }

                    @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                    /* renamed from: a */
                    public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                        ImageView imageView = (ImageView) weakReference2.get();
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                        Iterator<WeakReference<InterfaceC9073e>> it = C9069a.this.f26291a.iterator();
                        while (it.hasNext()) {
                            InterfaceC9073e interfaceC9073e = it.next().get();
                            if (interfaceC9073e != null) {
                                interfaceC9073e.mo29501a(bitmap, c9072d);
                            }
                        }
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public final void m30480a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if ("res".equalsIgnoreCase(scheme)) {
            m30477a(parse.getHost());
            return;
        }
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            m30479b(str, z);
        } else if (C7198a.h.f17585b.equalsIgnoreCase(scheme)) {
            m30478b(parse.getPath());
        }
    }
}
