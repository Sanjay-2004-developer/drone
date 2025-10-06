package com.iab.omid.library.adcolony.walking.p292a;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.walking.a.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6494b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f13592a;

    /* renamed from: d */
    protected final b f13593d;

    /* renamed from: com.iab.omid.library.adcolony.walking.a.b$a */
    public interface a {
        /* renamed from: a */
        void mo18963a(AbstractAsyncTaskC6494b abstractAsyncTaskC6494b);
    }

    /* renamed from: com.iab.omid.library.adcolony.walking.a.b$b */
    public interface b {
        /* renamed from: a */
        void mo18964a(JSONObject jSONObject);

        /* renamed from: b */
        JSONObject mo18965b();
    }

    public AbstractAsyncTaskC6494b(b bVar) {
        this.f13593d = bVar;
    }

    /* renamed from: a */
    public void m18960a(a aVar) {
        this.f13592a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f13592a;
        if (aVar != null) {
            aVar.mo18963a(this);
        }
    }

    /* renamed from: a */
    public void m18962a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
