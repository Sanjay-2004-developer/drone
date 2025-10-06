package com.amazon.aps.ads.util.adview;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.amazon.aps.ads.util.ApsAdExtensionsKt;
import com.amazon.device.ads.DTBAdMRAIDController;
import com.amazon.device.ads.DtbCommonUtils;
import com.amazon.device.ads.MraidCommand;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApsAdViewWebBridge.kt */
@Metadata(m29323d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0011J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0007R\"\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, m29324d2 = {"Lcom/amazon/aps/ads/util/adview/ApsAdViewWebBridge;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/amazon/aps/ads/util/adview/ApsWebBridgeListener;", "(Lcom/amazon/aps/ads/util/adview/ApsWebBridgeListener;)V", "executionException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getExecutionException", "()Ljava/lang/Exception;", "setExecutionException", "(Ljava/lang/Exception;)V", "getListener", "()Lcom/amazon/aps/ads/util/adview/ApsWebBridgeListener;", "echo", "", "json", "Lorg/json/JSONObject;", "handleMraidCommand", AdActivity.REQUEST_KEY_EXTRA, "handleServiceCall", "handleVideoEvent", "videoEvent", "logFromJavasScript", "message", "", "postMessage", "args", "DTBAndroidSDK_release"}, m29325k = 1, m29326mv = {1, 6, 0}, m29328xi = 48)
/* loaded from: classes.dex */
public class ApsAdViewWebBridge {
    private Exception executionException;
    private final ApsWebBridgeListener listener;

    public ApsAdViewWebBridge(ApsWebBridgeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final ApsWebBridgeListener getListener() {
        return this.listener;
    }

    public final Exception getExecutionException() {
        return this.executionException;
    }

    public final void setExecutionException(Exception exc) {
        this.executionException = exc;
    }

    @JavascriptInterface
    public final void postMessage(String args) {
        try {
            JSONObject jSONObject = new JSONObject(args);
            if (jSONObject.has("type")) {
                String string = jSONObject.getString("type");
                if (Intrinsics.areEqual(NotificationCompat.CATEGORY_SERVICE, string)) {
                    handleServiceCall(jSONObject);
                    return;
                } else if (Intrinsics.areEqual(CampaignEx.JSON_KEY_MRAID, string)) {
                    handleMraidCommand(jSONObject);
                    return;
                } else {
                    if (Intrinsics.areEqual("apsvid", string)) {
                        handleVideoEvent(jSONObject);
                        return;
                    }
                    return;
                }
            }
            ApsAdExtensionsKt.m1102e(this, "Unrecognized bridge call");
        } catch (JSONException e2) {
            ApsAdExtensionsKt.m1101d(this, Intrinsics.stringPlus("JSON conversion failed:", e2));
        }
    }

    public final void handleVideoEvent(JSONObject videoEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(videoEvent, "videoEvent");
        String string = videoEvent.getString("subtype");
        if (DtbCommonUtils.isNullOrWhiteSpace(string) || this.listener.getApsMraidHandler() == null) {
            return;
        }
        if (Intrinsics.areEqual(string, "AD_VIDEO_PLAYER_COMPLETED")) {
            DTBAdMRAIDController apsMraidHandler = this.listener.getApsMraidHandler();
            Intrinsics.checkNotNull(apsMraidHandler);
            apsMraidHandler.onVideoCompleted();
        } else {
            if (Intrinsics.areEqual(string, "AD_VIDEO_PLAYER_CLICKED")) {
                DTBAdMRAIDController apsMraidHandler2 = this.listener.getApsMraidHandler();
                Intrinsics.checkNotNull(apsMraidHandler2);
                apsMraidHandler2.onAdClicked();
                return;
            }
            ApsAdExtensionsKt.m1103i(this, Intrinsics.stringPlus(string, " video event not supported"));
        }
    }

    public final void handleServiceCall(JSONObject request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (Intrinsics.areEqual("log", request.getString("subtype"))) {
            String string = request.getJSONObject("arguments").getString("message");
            Intrinsics.checkNotNullExpressionValue(string, "arguments.getString(\"message\")");
            logFromJavasScript(string);
        }
    }

    public final void handleMraidCommand(JSONObject request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.executionException = null;
        String string = request.getString("subtype");
        Class<MraidCommand> findMraidCommandByName = MraidCommand.findMraidCommandByName(string);
        if (findMraidCommandByName == null) {
            ApsAdExtensionsKt.m1102e(this, "MRAID Command:" + ((Object) string) + " is not found");
            DTBAdMRAIDController apsMraidHandler = this.listener.getApsMraidHandler();
            Intrinsics.checkNotNull(apsMraidHandler);
            apsMraidHandler.fireErrorEvent(string, Intrinsics.stringPlus(string, " is not supported"));
            DTBAdMRAIDController apsMraidHandler2 = this.listener.getApsMraidHandler();
            Intrinsics.checkNotNull(apsMraidHandler2);
            apsMraidHandler2.commandCompleted(string);
            return;
        }
        try {
            MraidCommand newInstance = findMraidCommandByName.newInstance();
            if (newInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.amazon.device.ads.MraidCommand");
            }
            MraidCommand mraidCommand = newInstance;
            ApsAdExtensionsKt.m1101d(this, Intrinsics.stringPlus("execute command ", mraidCommand.getName()));
            mraidCommand.execute(request.getJSONObject("arguments"), this.listener.getApsMraidHandler());
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            this.executionException = e3;
            ApsAdExtensionsKt.m1102e(this, "Error execution command " + ((Object) string) + ' ' + ((Object) e3.getLocalizedMessage()));
        }
    }

    private final void logFromJavasScript(String message) {
        ApsAdExtensionsKt.m1101d(this, Intrinsics.stringPlus("mraid:JSNative: ", message));
    }

    public final void echo(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            int i2 = json.getInt("promiseId");
            String stringPlus = Intrinsics.stringPlus(json.getJSONObject("arguments").getString("greeting"), " Returned");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            final String format = String.format("window.promiseResolve(%d, '%s');", Arrays.copyOf(new Object[]{Integer.valueOf(i2), stringPlus}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazon.aps.ads.util.adview.ApsAdViewWebBridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ApsAdViewWebBridge.m31661echo$lambda0(ApsAdViewWebBridge.this, format);
                }
            });
        } catch (JSONException e2) {
            ApsAdExtensionsKt.m1101d(this, Intrinsics.stringPlus("JSON conversion failed:", e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: echo$lambda-0, reason: not valid java name */
    public static final void m31661echo$lambda0(ApsAdViewWebBridge this$0, String scriplet) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(scriplet, "$scriplet");
        this$0.listener.evaluateApsJavascript(scriplet, null);
    }
}
