package sg.bigo.ads.common.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import sg.bigo.ads.common.p467h.C9069a;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.utils.C9119d;

/* loaded from: classes4.dex */
public class AdImageView extends ImageView {

    /* renamed from: a */
    protected final C9069a f26518a;

    /* renamed from: b */
    private boolean f26519b;

    public AdImageView(Context context) {
        this(context, null);
    }

    public AdImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AdImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f26519b = false;
        this.f26518a = new C9069a(this);
    }

    /* renamed from: a */
    public final void m30814a() {
        this.f26518a.f26291a.clear();
    }

    /* renamed from: a */
    public final void m30815a(String str, boolean z) {
        this.f26518a.m30480a(str, z);
    }

    /* renamed from: a */
    public final void m30816a(InterfaceC9073e interfaceC9073e) {
        C9069a c9069a = this.f26518a;
        if (interfaceC9073e != null) {
            c9069a.f26291a.add(new WeakReference<>(interfaceC9073e));
        }
    }

    public void setBlurBorder(boolean z) {
        this.f26519b = z;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (!this.f26519b || bitmap == null) {
            super.setImageBitmap(bitmap);
        } else {
            super.setImageBitmap(C9119d.m30719a(bitmap));
        }
    }
}
