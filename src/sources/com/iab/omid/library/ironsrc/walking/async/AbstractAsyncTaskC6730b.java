package com.iab.omid.library.ironsrc.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.walking.async.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6730b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f14276a;

    /* renamed from: b */
    protected final b f14277b;

    /* renamed from: com.iab.omid.library.ironsrc.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo20016a(AbstractAsyncTaskC6730b abstractAsyncTaskC6730b);
    }

    /* renamed from: com.iab.omid.library.ironsrc.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo20017a();

        /* renamed from: a */
        void mo20018a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6730b(b bVar) {
        this.f14277b = bVar;
    }

    /* renamed from: a */
    public void m20013a(a aVar) {
        this.f14276a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f14276a;
        if (aVar != null) {
            aVar.mo20016a(this);
        }
    }

    /* renamed from: a */
    public void m20015a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
