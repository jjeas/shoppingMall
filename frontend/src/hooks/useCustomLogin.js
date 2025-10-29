import { useDispatch, useSelector } from "react-redux";
import { createSearchParams, Navigate, useNavigate } from "react-router-dom";
import { loginPostAsync, logout } from "../slices/loginSlice";
import { alignPropType } from "react-bootstrap/esm/types";

const useCustomLogin = () => {
  const navigate = useNavigate();
  const dispatch = useDispatch();

  const loginState = useSelector((state) => state.loginSlice); //로그인 상태
  const isLogin = loginState.email ? true : false; //로그인 여부
  const doLogin = async (loginParam) => {
    const action = await dispatch(loginPostAsync(loginParam));
    return action.payload;
  };
  const doLogout = () => dispatch(logout());

  const moveToPath = (path) => {
    navigate({ pathname: path }, { replace: true });
  };
  const moveToLogin = () => {
    navigate({ pathname: "/member/login" }, { replace: true });
  };
  const moveToLoginReturn = () => {
    return <Navigate replace to={"/member/login"} />;
  };

  const exceptionHandle = (ex) => {
    console.log("Exception----------------", ex);
    console.log(ex);
    const { resonse } = ex;
    console.log("res:", resonse);
    const errorMsg = ex.resonse.data.error;
    const errorStr = createSearchParams({ error: errorMsg }).toString();
    if (errorMsg === "Requried Login") {
      alert("로그인 해야만 합니다 ");
      navigate({ pathname: "/member/login", search: errorStr });
      return;
    }
    if (ex.response.data.error === "ERROR_ACCESSDENIED") {
      alert("해당메뉴를 사용할수 있는 권한이 없습니다");
      navigate({ pathname: "/member/login", search: errorStr });
      return;
    }
  };
  return {
    loginState,
    isLogin,
    doLogin,
    doLogout,
    moveToPath,
    moveToLogin,
    moveToLoginReturn,
    exceptionHandle,
  };
};

export default useCustomLogin;
