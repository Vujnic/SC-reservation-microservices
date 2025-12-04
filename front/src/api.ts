export interface CreateReservationRequest {
    clientId: number;
    timeSlotId: number;
}

export interface UpdateReservationRequest {
    status: string;
}

const BASE_URL = "http://localhost:8080/api";

export const api = {
    async createReservation(req: CreateReservationRequest) {
        const res = await fetch(`${BASE_URL}/reservations`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(req),
        });
        return res.json();
    },

    async updateReservation(id: number, req: UpdateReservationRequest) {
        const res = await fetch(`${BASE_URL}/reservations/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(req),
        });
        return res.json();
    },

    async getReservation(id: number) {
        const res = await fetch(`${BASE_URL}/reservations/${id}`);
        return res.json();
    },

    async getReservationsForClient(clientId: number) {
        const res = await fetch(`${BASE_URL}/reservations/by-client/${clientId}`);
        return res.json();
    }
};