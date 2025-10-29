import { useDispatch, useSelector } from "react-redux";
import { getCartItemsAsync, postChangeCartAsync } from "../slices/cartSlice";

const useCustomCart = () => {
  console.log("여기는 호출이 되는가?", useCustomCart);
  const cartItems = useSelector((state) => state.cartSlice);
  console.log("나와라나와라", cartItems);
  // const { items = [], status, error } = useSelector((s) => s.cart ?? {});
  // const cartItems = items;

  const dispatch = useDispatch();

  const refreshCart = () => {
    dispatch(getCartItemsAsync());
  };

  const changeCart = (param) => {
    dispatch(postChangeCartAsync(param));
  };

  return { cartItems, refreshCart, changeCart };
};

export default useCustomCart;
