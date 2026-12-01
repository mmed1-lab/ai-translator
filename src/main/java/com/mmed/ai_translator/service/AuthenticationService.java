package com.mmed.ai_translator.service;

import com.mmed.ai_translator.dto.AuthDto;

public interface AuthenticationService {

    String authentication(AuthDto req);

}
