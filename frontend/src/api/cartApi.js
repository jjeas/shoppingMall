import { API_SERVER_HOST } from "./commonApi";
import jwtAxios from "../utils/jwtUtil";
const host = `${API_SERVER_HOST}/api/cart`;
export const getCartItems = async () => {
  console.log("cart  list 들어왔어요 ");
  console.log("backend로부터 온데이터 ", host);
  const res = await jwtAxios.get(`${host}/items`);
  return res.data;
};
export const postChangeCart = async (cartItem) => {
  console.log(cartItem);
  const res = await jwtAxios.post(`${host}/change`, cartItem);
  console.log("backend 로 부터 온 데이터 ", res);
  return res.data;
};
