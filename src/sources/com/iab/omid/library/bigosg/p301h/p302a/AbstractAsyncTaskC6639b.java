package com.iab.omid.library.bigosg.p301h.p302a;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.h.a.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6639b extends AsyncTask<Object, Void, String> {

    /* renamed from: d */
    a f14015d;

    /* renamed from: e */
    protected final b f14016e;

    /* renamed from: com.iab.omid.library.bigosg.h.a.b$a */
    public interface a {
        /* renamed from: a */
        void mo19551a();
    }

    /* renamed from: com.iab.omid.library.bigosg.h.a.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo19552a();

        /* renamed from: a */
        void mo19553a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6639b(b bVar) {
        this.f14016e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f14015d;
        if (aVar != null) {
            aVar.mo19551a();
        }
    }

    /* renamed from: a */
    public final void m19550a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
