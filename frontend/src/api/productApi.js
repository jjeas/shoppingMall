import { API_SERVER_HOST } from "./commonApi";
import jwtAxios from "../utils/jwtUtil";
const host = `${API_SERVER_HOST}/api/products`;

export const getList = async (pageParam) => {
  console.log("product list 들어왔어요 ");
  const { page, size } = pageParam;
  var str = `${host}/list`;
  console.log("backend로부터 온데이터 ", str);
  const res = await jwtAxios.get(str, { params: { page, size } });
  return res.data;
};
export const postAdd = async (product) => {
  //{files:[],pdesc:"",pname:"",price:60}
  console.log(product);
  const header = { headers: { "Content-Type": "multipart/form-data" } };
  const res = await jwtAxios.post(`${host}/`, product, header);
  console.log("backend 로 부터 온 데이터 ", res);
  return res.data;
};
export const getOne = async (pno) => {
  const res = await jwtAxios.get(`${host}/${pno}`);
  return res.data;
};

export const putProduct = async (pno, product) => {
  const header = { headers: { "Content-Type": "multipart/form-data" } };
  const res = await jwtAxios.put(`${host}/${pno}`, product, header);
  return res.data;
};

export const deleteProduct = async (pno) => {
  const res = await jwtAxios.delete(`${host}/${pno}`);
  return res.data;
};
