package com.biz_track.biz_track.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class JwtDTO {
    private String token;
    private String type;
    private String username;
    private String email;
    private String name;
    private List<String> roles;
}
