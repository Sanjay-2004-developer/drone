package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.dislike.C3058d;
import com.bytedance.sdk.openadsdk.dislike.DialogC3057c;
import com.bytedance.sdk.openadsdk.dislike.DialogC3059e;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class TTAdDislikeDialog extends PAGFrameLayout {

    /* renamed from: a */
    private View f9818a;

    /* renamed from: b */
    private TTDislikeListView f9819b;

    /* renamed from: c */
    private TTDislikeListView f9820c;

    /* renamed from: d */
    private RelativeLayout f9821d;

    /* renamed from: e */
    private View f9822e;

    /* renamed from: f */
    private DialogC3057c.b f9823f;

    /* renamed from: g */
    private DialogC3057c.b f9824g;

    /* renamed from: h */
    private AbstractC2944q f9825h;

    /* renamed from: i */
    private InterfaceC2750a f9826i;

    /* renamed from: j */
    private Context f9827j;

    /* renamed from: k */
    private boolean f9828k;

    /* renamed from: l */
    private DialogC3059e f9829l;

    /* renamed from: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog$a */
    public interface InterfaceC2750a {
        /* renamed from: a */
        void mo13741a(int i2, FilterWord filterWord);

        /* renamed from: a */
        void mo13742a(View view);

        /* renamed from: b */
        void mo13743b(View view);

        /* renamed from: c */
        void mo13744c(View view);
    }

    public TTAdDislikeDialog(Context context, AbstractC2944q abstractC2944q) {
        this(context.getApplicationContext());
        this.f9827j = context;
        this.f9825h = abstractC2944q;
        m14480d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TTAdDislikeDialog(Context context) {
        this(context, (AttributeSet) null);
    }

    public TTAdDislikeDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTAdDislikeDialog(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f9828k = false;
        m14474a(context, attributeSet);
    }

    /* renamed from: a */
    private void m14474a(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTAdDislikeDialog.this.m14485b();
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.f9818a = new C3058d().m17681a(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = C3165ad.m18372b(getContext(), 20.0f);
        layoutParams.rightMargin = C3165ad.m18372b(getContext(), 20.0f);
        this.f9818a.setLayoutParams(layoutParams);
        this.f9818a.setClickable(true);
        m14481e();
        m14480d();
    }

    /* renamed from: d */
    private void m14480d() {
        if (this.f9825h == null) {
            return;
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        DialogC3057c.b bVar = new DialogC3057c.b(from, this.f9825h.mo16305ae());
        this.f9823f = bVar;
        this.f9819b.setAdapter((ListAdapter) bVar);
        DialogC3057c.b bVar2 = new DialogC3057c.b(from, new ArrayList());
        this.f9824g = bVar2;
        bVar2.m17680a(false);
        this.f9820c.setAdapter((ListAdapter) this.f9824g);
        this.f9819b.setMaterialMeta(this.f9825h.mo16303ac());
        this.f9820c.setMaterialMeta(this.f9825h.mo16303ac());
    }

    /* renamed from: e */
    private void m14481e() {
        this.f9821d = (RelativeLayout) this.f9818a.findViewById(C3174i.f13175bk);
        this.f9822e = this.f9818a.findViewById(C3174i.f13178bn);
        PAGTextView pAGTextView = (PAGTextView) this.f9818a.findViewById(C3174i.f13189by);
        TextView textView = (TextView) this.f9818a.findViewById(C3174i.f13176bl);
        TextView textView2 = (TextView) this.f9818a.findViewById(C3174i.f13177bm);
        textView.setText(C2535s.m13523a(getContext(), "tt_dislike_header_tv_back"));
        textView2.setText(C2535s.m13523a(getContext(), "tt_dislike_header_tv_title"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTAdDislikeDialog.this.m14482f();
                if (TTAdDislikeDialog.this.f9826i != null) {
                    TTAdDislikeDialog.this.f9826i.mo13744c(view);
                }
            }
        });
        if (pAGTextView != null) {
            pAGTextView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTAdDislikeDialog.this.m14486c();
                }
            });
        }
        TTDislikeListView tTDislikeListView = (TTDislikeListView) this.f9818a.findViewById(C3174i.f13179bo);
        this.f9819b = tTDislikeListView;
        tTDislikeListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.4
            /* JADX WARN: Type inference failed for: r1v6, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                try {
                    FilterWord filterWord = (FilterWord) adapterView.getAdapter().getItem(i2);
                    if (filterWord.hasSecondOptions()) {
                        TTAdDislikeDialog.this.m14475a(filterWord);
                        if (TTAdDislikeDialog.this.f9826i != null) {
                            TTAdDislikeDialog.this.f9826i.mo13741a(i2, filterWord);
                            return;
                        }
                        return;
                    }
                } catch (Throwable unused) {
                }
                if (TTAdDislikeDialog.this.f9826i != null) {
                    try {
                        TTAdDislikeDialog.this.f9826i.mo13741a(i2, TTAdDislikeDialog.this.f9825h.mo16305ae().get(i2));
                    } catch (Throwable unused2) {
                    }
                }
                TTAdDislikeDialog.this.m14485b();
            }
        });
        TTDislikeListView tTDislikeListView2 = (TTDislikeListView) this.f9818a.findViewById(C3174i.f13180bp);
        this.f9820c = tTDislikeListView2;
        tTDislikeListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.5
            /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                if (TTAdDislikeDialog.this.f9826i != null) {
                    try {
                        TTAdDislikeDialog.this.f9826i.mo13741a(i2, (FilterWord) adapterView.getAdapter().getItem(i2));
                    } catch (Throwable unused) {
                    }
                }
                TTAdDislikeDialog.this.m14485b();
            }
        });
    }

    /* renamed from: a */
    public void m14484a() {
        C2528l.m13477b("TTAD.DisLD", "showDislike: ");
        if (this.f9818a.getParent() == null) {
            addView(this.f9818a);
        }
        m14482f();
        setVisibility(0);
        this.f9828k = true;
        InterfaceC2750a interfaceC2750a = this.f9826i;
        if (interfaceC2750a != null) {
            interfaceC2750a.mo13742a(this);
        }
    }

    /* renamed from: b */
    public void m14485b() {
        setVisibility(8);
        this.f9828k = false;
        InterfaceC2750a interfaceC2750a = this.f9826i;
        if (interfaceC2750a != null) {
            interfaceC2750a.mo13743b(this);
        }
    }

    public void setCallback(InterfaceC2750a interfaceC2750a) {
        this.f9826i = interfaceC2750a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m14482f() {
        RelativeLayout relativeLayout = this.f9821d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        View view = this.f9822e;
        if (view != null) {
            view.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView = this.f9819b;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(0);
        }
        DialogC3057c.b bVar = this.f9824g;
        if (bVar != null) {
            bVar.m17678a();
        }
        TTDislikeListView tTDislikeListView2 = this.f9820c;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14475a(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        DialogC3057c.b bVar = this.f9824g;
        if (bVar != null) {
            bVar.m17679a(filterWord.getOptions());
        }
        RelativeLayout relativeLayout = this.f9821d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        View view = this.f9822e;
        if (view != null) {
            view.setVisibility(0);
        }
        TTDislikeListView tTDislikeListView = this.f9819b;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView2 = this.f9820c;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(0);
        }
    }

    /* renamed from: c */
    public void m14486c() {
        Context context = this.f9827j;
        if (context instanceof Activity) {
            boolean z = !((Activity) context).isFinishing();
            DialogC3059e dialogC3059e = new DialogC3059e(this.f9827j);
            this.f9829l = dialogC3059e;
            dialogC3059e.m17694a(m14483g());
            this.f9829l.m17695a(this.f9825h.mo16303ac(), this.f9825h.mo16315ao().toString());
            if (!z || this.f9829l.isShowing()) {
                return;
            }
            this.f9829l.show();
        }
    }

    /* renamed from: g */
    private DialogC3059e.a m14483g() {
        return new DialogC3059e.a() { // from class: com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.6
            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: b */
            public void mo14489b() {
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: a */
            public void mo14487a() {
                TTAdDislikeDialog.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: c */
            public void mo14490c() {
                TTAdDislikeDialog.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: d */
            public void mo14491d() {
                TTAdDislikeDialog.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.dislike.DialogC3059e.a
            /* renamed from: a */
            public void mo14488a(int i2, FilterWord filterWord) {
                if (TTAdDislikeDialog.this.f9826i != null) {
                    TTAdDislikeDialog.this.f9826i.mo13741a(i2, filterWord);
                    TTAdDislikeDialog.this.f9826i.mo13743b(TTAdDislikeDialog.this);
                }
            }
        };
    }
}
