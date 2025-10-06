package sg.bigo.ads.core.landing;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import java.io.Serializable;
import java.util.ArrayList;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;

/* loaded from: classes4.dex */
public class FileChooser {

    /* renamed from: a */
    final Activity f27590a;

    /* renamed from: b */
    ValueCallback<Uri> f27591b;

    /* renamed from: c */
    ValueCallback<Uri[]> f27592c;

    public FileChooser(Activity activity) {
        this.f27590a = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Serializable, java.lang.Object[]] */
    /* renamed from: a */
    final void m31354a(String... strArr) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            for (String str : strArr) {
                if (!C9132q.m30789a((CharSequence) str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            intent.setType("*/*");
        } else {
            intent.setType((String) arrayList.get(0));
            if (arrayList.size() > 1) {
                intent.putExtra("android.intent.extra.MIME_TYPES", (Serializable) arrayList.toArray());
            }
        }
        this.f27590a.startActivityForResult(Intent.createChooser(intent, "Select File"), 101);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        C9080a.m30531a(0, 3, "FileChooser", "openFileChooser");
        this.f27591b = valueCallback;
        m31354a(str);
    }
}
