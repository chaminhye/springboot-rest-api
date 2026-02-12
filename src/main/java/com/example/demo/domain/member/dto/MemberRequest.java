package com.example.demo.domain.member.dto;

import com.example.demo.domain.member.entity.Member;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class MemberRequest {

    @Getter
    @NoArgsConstructor
    public static class Create {

        @NotBlank(message = "이메일은 필수입니다")
        @Email(message = "올바른 이메일 형식이 아닙니다")
        private String email;

        @NotBlank(message = "비밀번호는 필수입니다")
        @Size(min = 8, message = "비밀번호는 8자 이상이어야 합니다")
        private String password;

        @NotBlank(message = "이름은 필수입니다")
        private String name;

        private String phone;

        private String address;

        public Member toEntity(String encodedPassword) {
            return Member.builder()
                    .email(this.email)
                    .password(encodedPassword)
                    .name(this.name)
                    .phone(this.phone)
                    .address(this.address)
                    .build();
        }
    }

    @Getter
    @NoArgsConstructor
    public static class Update {

        @NotBlank(message = "이름은 필수입니다")
        private String name;

        private String phone;

        private String address;
    }
}

