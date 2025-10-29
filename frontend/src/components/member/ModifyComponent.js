import { useEffect, useState } from "react";
import { useSelector } from "react-redux";
import { modifyMember } from "../../api/memberApi";
import useCustomLogin from "../../hooks/useCustomLogin";
import ResultModal from "../common/ResultModal";
const initState = { email: "", pw: "", nickname: "" };
const ModifyComponent = () => {
  const [member, setMember] = useState(initState);
  const loginInfo = useSelector((state) => state.loginSlice);
  console.log("수정 페이지에서 loginInfo:", loginInfo);
  const { moveToLogin } = useCustomLogin();
  const [result, setResult] = useState();
  useEffect(() => {
    setMember({ ...loginInfo });
  }, [loginInfo]);
  const handleChange = (e) => {
    const { name, value } = e.target;
    member[name] = value;
    setMember({ ...member });
  };
  const handleClickModify = () => {
    modifyMember(member).then((r) => setResult("Modified"));
  };
  const closeModal = () => {
    setResult(null);
    moveToLogin();
  };
  return (
    <div className="mt-6">
      {result ? (
        <ResultModal
          title={"회원정보"}
          content={"정보수정완료"}
          callbackFn={closeModal}
        ></ResultModal>
      ) : (
        <></>
      )}
      <div className="flex justify-center">
        <div className="relative mb-4 flex w-full flex-wrap items-stretch">
          <div className="w-1/5 p-6 text-right font-bold">이메일</div>
          <input
            type="email"
            name="email"
            value={member.email}
            readOnly
            className="w-4/5 p-6 rounded-r border border-solid border-neutral-300 shadow-md"
          />
        </div>
      </div>
      <div className="flex justify-center">
        <div className="relative mb-4 flex w-full flex-wrap items-stretch">
          <div className="w-1/5 p-6 text-right font-bold">암호</div>
          <input
            type="password"
            name="pw"
            value={member.pw}
            onChange={handleChange}
            className="w-4/5 p-6 rounded-r border border-solid border-neutral-300 shadow-md"
          />
        </div>
      </div>
      <div className="flex justify-center">
        <div className="relative mb-4 flex w-full flex-wrap items-stretch">
          <div className="w-1/5 p-6 text-right font-bold">별명</div>
          <input
            type="text"
            name="nickname"
            value={member.nickname}
            onChange={handleChange}
            className="w-4/5 p-6 rounded-r border border-solid border-neutral-300 shadow-md"
          />
        </div>
      </div>
      <div className="flex justify-center">
        <div className="relative mb-4 flex w-full flex-wrap justify-end">
          <button
            type="button"
            onClick={handleClickModify}
            className="rounded p-4 m-2 text-xl w-32 text-white bg-blue-500"
          >
            수정
          </button>
        </div>
      </div>
    </div>
  );
};

export default ModifyComponent;
