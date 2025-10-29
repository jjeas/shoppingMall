import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import { getCartItems, postChangeCart } from "../api/cartApi";
export const getCartItemsAsync = createAsyncThunk("getCartItemsAsync", () =>
  getCartItems()
);
export const postChangeCartAsync = createAsyncThunk(
  "postChangeCartAsync",
  (param) => postChangeCart(param)
);
const initState = [];
const cartSlice = createSlice({
  name: "cartSlice",
  initialState: initState,
  extraReducers: (builder) => {
    builder
      // .addCase(getCartItemsAsync.pending, (state) => {
      //   state.status = "loading";
      //   console.log("getCartItemsAsync pending");
      // })
      .addCase(getCartItemsAsync.fulfilled, (state, action) => {
        console.log("getCartItemsAsync fulfilled");
        return action.payload;
      })
      // .addCase(getCartItemsAsync.rejected, (state, action) => {
      //   state.status = "failed";
      //   state.error = "";
      //   return action.payload;
      // })
      .addCase(postChangeCartAsync.fulfilled, (state, action) => {
        console.log("postChnageCartAsync fulfilled");
        return action.payload;
      });
  },
});
export default cartSlice.reducer;
