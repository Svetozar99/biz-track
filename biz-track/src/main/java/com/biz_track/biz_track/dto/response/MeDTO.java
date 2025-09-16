package com.biz_track.biz_track.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MeDTO {

    private Long id;
    private String username;
    private String email;
    private String role;

}
