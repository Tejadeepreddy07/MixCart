import axios from "axios";

const BASE_URL = "http://localhost:9090/api/payment";

export const createOrder = async () => {
  return axios.post(`${BASE_URL}/create`, {}, { withCredentials: true });
};

export const verifyPayment = async (orderId, paymentId, signature) => {
  return axios.post(`${BASE_URL}/verify`, null, {
    params: {
      razorpayOrderId: orderId,
      razorpayPaymentId: paymentId,
      razorpaySignature: signature,
    },
    withCredentials: true,
  });
};
