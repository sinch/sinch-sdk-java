package com.sinch.sdk.domains.voice.models.v2.calls.logs.internal;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(using = CallLogEntryInternalImpl.CallLogEntryInternalImplDeserializer.class)
public interface CallLogEntryInternal {}
