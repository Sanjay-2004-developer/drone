package com.vungle.ads.internal.model;

import com.vungle.ads.internal.model.ConfigPayload;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ConfigPayload.kt */
@Metadata(m29323d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m29324d2 = {"com/vungle/ads/internal/model/ConfigPayload.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/vungle/ads/internal/model/ConfigPayload;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class ConfigPayload$$serializer implements GeneratedSerializer<ConfigPayload> {
    public static final ConfigPayload$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ConfigPayload$$serializer configPayload$$serializer = new ConfigPayload$$serializer();
        INSTANCE = configPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload", configPayload$$serializer, 15);
        pluginGeneratedSerialDescriptor.addElement("endpoints", true);
        pluginGeneratedSerialDescriptor.addElement("placements", true);
        pluginGeneratedSerialDescriptor.addElement("config", true);
        pluginGeneratedSerialDescriptor.addElement("gdpr", true);
        pluginGeneratedSerialDescriptor.addElement("logging", true);
        pluginGeneratedSerialDescriptor.addElement("crash_report", true);
        pluginGeneratedSerialDescriptor.addElement("viewability", true);
        pluginGeneratedSerialDescriptor.addElement("ad_load_optimization", true);
        pluginGeneratedSerialDescriptor.addElement("ri", true);
        pluginGeneratedSerialDescriptor.addElement(Cookie.COPPA_DISABLE_AD_ID, true);
        pluginGeneratedSerialDescriptor.addElement(Cookie.CONFIG_EXTENSION, true);
        pluginGeneratedSerialDescriptor.addElement("template", true);
        pluginGeneratedSerialDescriptor.addElement("log_metrics", true);
        pluginGeneratedSerialDescriptor.addElement("session", true);
        pluginGeneratedSerialDescriptor.addElement("reuse_assets", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ConfigPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(ConfigPayload$Endpoints$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(new ArrayListSerializer(Placement$$serializer.INSTANCE)), BuiltinSerializersKt.getNullable(ConfigPayload$ConfigSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$GDPRSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$LoggingSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$CrashReportSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$ViewabilitySettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$LoadOptimizationSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$ReportIncentivizedSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$Template$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$LogMetricsSettings$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ConfigPayload$Session$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(CleverCache$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public ConfigPayload deserialize(Decoder decoder) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder beginStructure = decoder.beginStructure(descriptor2);
        if (beginStructure.decodeSequentially()) {
            Object decodeNullableSerializableElement = beginStructure.decodeNullableSerializableElement(descriptor2, 0, ConfigPayload$Endpoints$$serializer.INSTANCE, null);
            Object decodeNullableSerializableElement2 = beginStructure.decodeNullableSerializableElement(descriptor2, 1, new ArrayListSerializer(Placement$$serializer.INSTANCE), null);
            Object decodeNullableSerializableElement3 = beginStructure.decodeNullableSerializableElement(descriptor2, 2, ConfigPayload$ConfigSettings$$serializer.INSTANCE, null);
            obj8 = beginStructure.decodeNullableSerializableElement(descriptor2, 3, ConfigPayload$GDPRSettings$$serializer.INSTANCE, null);
            obj = beginStructure.decodeNullableSerializableElement(descriptor2, 4, ConfigPayload$LoggingSettings$$serializer.INSTANCE, null);
            obj15 = beginStructure.decodeNullableSerializableElement(descriptor2, 5, ConfigPayload$CrashReportSettings$$serializer.INSTANCE, null);
            obj14 = beginStructure.decodeNullableSerializableElement(descriptor2, 6, ConfigPayload$ViewabilitySettings$$serializer.INSTANCE, null);
            obj13 = beginStructure.decodeNullableSerializableElement(descriptor2, 7, ConfigPayload$LoadOptimizationSettings$$serializer.INSTANCE, null);
            obj12 = beginStructure.decodeNullableSerializableElement(descriptor2, 8, ConfigPayload$ReportIncentivizedSettings$$serializer.INSTANCE, null);
            obj11 = beginStructure.decodeNullableSerializableElement(descriptor2, 9, BooleanSerializer.INSTANCE, null);
            obj10 = beginStructure.decodeNullableSerializableElement(descriptor2, 10, StringSerializer.INSTANCE, null);
            obj9 = beginStructure.decodeNullableSerializableElement(descriptor2, 11, ConfigPayload$Template$$serializer.INSTANCE, null);
            obj7 = beginStructure.decodeNullableSerializableElement(descriptor2, 12, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, null);
            obj2 = decodeNullableSerializableElement2;
            i2 = 32767;
            obj5 = beginStructure.decodeNullableSerializableElement(descriptor2, 13, ConfigPayload$Session$$serializer.INSTANCE, null);
            obj4 = decodeNullableSerializableElement;
            obj3 = beginStructure.decodeNullableSerializableElement(descriptor2, 14, CleverCache$$serializer.INSTANCE, null);
            obj6 = decodeNullableSerializableElement3;
        } else {
            Object obj18 = null;
            Object obj19 = null;
            Object obj20 = null;
            Object obj21 = null;
            Object obj22 = null;
            Object obj23 = null;
            Object obj24 = null;
            Object obj25 = null;
            obj = null;
            Object obj26 = null;
            Object obj27 = null;
            Object obj28 = null;
            Object obj29 = null;
            Object obj30 = null;
            Object obj31 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(descriptor2);
                switch (decodeElementIndex) {
                    case -1:
                        obj20 = obj20;
                        obj19 = obj19;
                        obj18 = obj18;
                        z = false;
                    case 0:
                        obj16 = obj18;
                        obj31 = beginStructure.decodeNullableSerializableElement(descriptor2, 0, ConfigPayload$Endpoints$$serializer.INSTANCE, obj31);
                        i3 |= 1;
                        obj20 = obj20;
                        obj19 = obj19;
                        obj18 = obj16;
                    case 1:
                        obj18 = beginStructure.decodeNullableSerializableElement(descriptor2, 1, new ArrayListSerializer(Placement$$serializer.INSTANCE), obj18);
                        i3 |= 2;
                        obj20 = obj20;
                        obj19 = obj19;
                    case 2:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj19 = beginStructure.decodeNullableSerializableElement(descriptor2, 2, ConfigPayload$ConfigSettings$$serializer.INSTANCE, obj19);
                        i3 |= 4;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 3:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj28 = beginStructure.decodeNullableSerializableElement(descriptor2, 3, ConfigPayload$GDPRSettings$$serializer.INSTANCE, obj28);
                        i3 |= 8;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 4:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj = beginStructure.decodeNullableSerializableElement(descriptor2, 4, ConfigPayload$LoggingSettings$$serializer.INSTANCE, obj);
                        i3 |= 16;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 5:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj27 = beginStructure.decodeNullableSerializableElement(descriptor2, 5, ConfigPayload$CrashReportSettings$$serializer.INSTANCE, obj27);
                        i3 |= 32;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 6:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj25 = beginStructure.decodeNullableSerializableElement(descriptor2, 6, ConfigPayload$ViewabilitySettings$$serializer.INSTANCE, obj25);
                        i3 |= 64;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 7:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj24 = beginStructure.decodeNullableSerializableElement(descriptor2, 7, ConfigPayload$LoadOptimizationSettings$$serializer.INSTANCE, obj24);
                        i3 |= 128;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 8:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj23 = beginStructure.decodeNullableSerializableElement(descriptor2, 8, ConfigPayload$ReportIncentivizedSettings$$serializer.INSTANCE, obj23);
                        i3 |= 256;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 9:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj26 = beginStructure.decodeNullableSerializableElement(descriptor2, 9, BooleanSerializer.INSTANCE, obj26);
                        i3 |= 512;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 10:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj22 = beginStructure.decodeNullableSerializableElement(descriptor2, 10, StringSerializer.INSTANCE, obj22);
                        i3 |= 1024;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 11:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj21 = beginStructure.decodeNullableSerializableElement(descriptor2, 11, ConfigPayload$Template$$serializer.INSTANCE, obj21);
                        i3 |= 2048;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 12:
                        obj16 = obj18;
                        obj29 = beginStructure.decodeNullableSerializableElement(descriptor2, 12, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, obj29);
                        i3 |= 4096;
                        obj20 = obj20;
                        obj30 = obj30;
                        obj18 = obj16;
                    case 13:
                        obj16 = obj18;
                        obj17 = obj20;
                        obj30 = beginStructure.decodeNullableSerializableElement(descriptor2, 13, ConfigPayload$Session$$serializer.INSTANCE, obj30);
                        i3 |= 8192;
                        obj20 = obj17;
                        obj18 = obj16;
                    case 14:
                        obj16 = obj18;
                        obj20 = beginStructure.decodeNullableSerializableElement(descriptor2, 14, CleverCache$$serializer.INSTANCE, obj20);
                        i3 |= 16384;
                        obj18 = obj16;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            obj2 = obj18;
            Object obj32 = obj19;
            obj3 = obj20;
            obj4 = obj31;
            i2 = i3;
            obj5 = obj30;
            obj6 = obj32;
            obj7 = obj29;
            obj8 = obj28;
            Object obj33 = obj27;
            obj9 = obj21;
            obj10 = obj22;
            obj11 = obj26;
            obj12 = obj23;
            obj13 = obj24;
            obj14 = obj25;
            obj15 = obj33;
        }
        beginStructure.endStructure(descriptor2);
        return new ConfigPayload(i2, (ConfigPayload.Endpoints) obj4, (List) obj2, (ConfigPayload.ConfigSettings) obj6, (ConfigPayload.GDPRSettings) obj8, (ConfigPayload.LoggingSettings) obj, (ConfigPayload.CrashReportSettings) obj15, (ConfigPayload.ViewabilitySettings) obj14, (ConfigPayload.LoadOptimizationSettings) obj13, (ConfigPayload.ReportIncentivizedSettings) obj12, (Boolean) obj11, (String) obj10, (ConfigPayload.Template) obj9, (ConfigPayload.LogMetricsSettings) obj7, (ConfigPayload.Session) obj5, (CleverCache) obj3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, ConfigPayload value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder beginStructure = encoder.beginStructure(descriptor2);
        ConfigPayload.write$Self(value, beginStructure, descriptor2);
        beginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
