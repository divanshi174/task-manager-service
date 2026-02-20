
import { createSlice } from '@reduxjs/toolkit';
const slice = createSlice({
 name:'auth', initialState: { token:null },
 reducers:{ setToken:(s,a)=>{s.token=a.payload;} }
});
export const { setToken } = slice.actions;
export default slice.reducer;
