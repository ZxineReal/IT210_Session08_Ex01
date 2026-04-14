package org.example.session08_bai1.model;

import jakarta.validation.constraints.NotBlank;

public class AddressDTO {
    @NotBlank(message = "Tên người nhận không được thiếu")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được thiếu")
    private String detailedAddress;

    public AddressDTO() {
    }

    public AddressDTO(String receiverName, String detailedAddress) {
        this.receiverName = receiverName;
        this.detailedAddress = detailedAddress;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }

}
