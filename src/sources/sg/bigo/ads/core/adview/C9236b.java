package sg.bigo.ads.core.adview;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import sg.bigo.ads.api.AbstractC8990a;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.adview.C9238d;
import sg.bigo.ads.core.adview.C9238d.b;

/* renamed from: sg.bigo.ads.core.adview.b */
/* loaded from: classes4.dex */
public final class C9236b extends AbstractC9237c {
    public C9236b(AbstractC8990a<?> abstractC8990a) {
        super(abstractC8990a);
    }

    /* renamed from: a */
    public final void m31056a(InterfaceC9007c interfaceC9007c, final String str) {
        if (interfaceC9007c == null) {
            return;
        }
        this.f27253a.removeAllViews();
        InterfaceC9007c.e mo30127y = interfaceC9007c.mo30127y();
        AdImageView adImageView = new AdImageView(this.f27253a.getContext());
        String mo30151a = mo30127y != null ? mo30127y.mo30151a() : "";
        final String mo30152b = mo30127y != null ? mo30127y.mo30152b() : "";
        adImageView.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.b.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str2;
                AbstractC8990a<?> abstractC8990a = C9236b.this.f27253a;
                String str3 = mo30152b;
                String str4 = str;
                C9238d.a aVar = new C9238d.a(abstractC8990a);
                aVar.f27257b = str3;
                aVar.f27258c = str4;
                C9238d c9238d = new C9238d(aVar, (byte) 0);
                View view2 = c9238d.f27255a.f27256a;
                Activity activity = null;
                while (view2.getParent() instanceof View) {
                    view2 = (View) view2.getParent();
                    Context context = view2.getContext();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                }
                if (activity == null) {
                    str2 = "Cannot find Activity from container view";
                } else {
                    if (!C9238d.f27254b) {
                        C9238d.b bVar = c9238d.new b(activity);
                        if (C9132q.m30789a((CharSequence) c9238d.f27255a.f27257b) && C9132q.m30789a((CharSequence) c9238d.f27255a.f27258c)) {
                            return;
                        }
                        bVar.show();
                        C9238d.f27254b = true;
                        return;
                    }
                    str2 = "Feedback dialog is showing. Cannot show again.";
                }
                C9080a.m30535b("Feedback", str2);
            }
        });
        if (TextUtils.isEmpty(mo30151a)) {
            return;
        }
        adImageView.m30815a(mo30151a, interfaceC9007c.mo30100aa());
        adImageView.setLayoutParams(new FrameLayout.LayoutParams(C9120e.m30723a(this.f27253a.getContext(), 16), C9120e.m30723a(this.f27253a.getContext(), 16), 17));
        mo31058a(adImageView);
    }
}
