// src/api/kakaoApi.js
import axios from "axios";
import { API_SERVER_HOST } from "./commonApi";

// src/api/kakaoApi.js
const REST_API_KEY = "a36ce7157fc7f649e21b2725cbec253a"; // ✅ REST API 키로 교체
const REDIRECT_URI = "http://localhost:3000/member/kakao";

export const getKakaoLoginLink = () => {
  const scope = encodeURIComponent("profile_nickname account_email");
  return (
    "https://kauth.kakao.com/oauth/authorize" +
    `?client_id=${REST_API_KEY}` + // ✅ REST 키
    `&redirect_uri=${encodeURIComponent(REDIRECT_URI)}` + // ✅ 콘솔 등록값과 완전 일치
    `&response_type=code` +
    `&scope=${scope}` +
    `&prompt=consent`
  );
};

export const getAccessToken = async (authCode) => {
  const params = new URLSearchParams();
  params.append("grant_type", "authorization_code");
  params.append("client_id", REST_API_KEY); // ✅ REST 키
  params.append("redirect_uri", REDIRECT_URI);
  params.append("code", authCode);
  // params.append("client_secret", "YOUR_CLIENT_SECRET");      // 설정했다면 필수

  const { data } = await axios.post(
    "https://kauth.kakao.com/oauth/token",
    params,
    {
      headers: {
        "Content-Type": "application/x-www-form-urlencoded;charset=utf-8",
      },
    }
  );
  return data.access_token;
};

export const getMemberWithAccessToken = async (accessToken) => {
  const res = await axios.get(
    `${API_SERVER_HOST}/api/member/kakao?accessToken=${accessToken}`
  );
  return res.data;
};
