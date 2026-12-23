package hk.gov.gcis.rm.payment.datastructure.payselect;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.ISubType;

/**
 * The Class SelectionPageInfo.
 */
public class SelectionPageInfo implements Serializable, Cloneable {

	/** The Constant serialVersionUID. */
	@Serial
	private static final long serialVersionUID = -3447545599807788927L;

	/** The selection entry list. */
	List<SelectionEntry> selectionEntryList;

	/** The message list. */
	List<Message> messageList;

	/**
	 * Instantiates a new selection page information.
	 */
	public SelectionPageInfo() {
		selectionEntryList = new ArrayList<SelectionEntry>();
		messageList = new ArrayList<Message>();
	}

	/**
	 * Gets the selection entry list.
	 *
	 * @return the selection entry list
	 */
	public List<SelectionEntry> getSelectionEntryList() {
		return selectionEntryList;
	}

	/**
	 * Sets the selection entry list.
	 *
	 * @param selectionEntryList
	 *            the new selection entry list
	 */
	public void setSelectionEntryList(List<SelectionEntry> selectionEntryList) {
		this.selectionEntryList = selectionEntryList;
	}

	/**
	 * Get all related messages.
	 *
	 * @return Message array
	 */
	public Message[] getFilteredMessages() {
		// filter all message that is not required
		List<Message> filterMessage = new ArrayList<Message>();
		if (messageList != null) {
			for (Message message : messageList) {
				boolean isMatchCondition = false;
				if (selectionEntryList == null || selectionEntryList.size() == 0) {
					isMatchCondition = message.isMatchCondition(null, null, null, null);
				} else {
					for (SelectionEntry entry : selectionEntryList) {
						isMatchCondition = message.isMatchCondition(entry.getFiCode(), entry.getPaymentMethodCode(),
								entry.getChannelType(), entry.getSubType());
						if (isMatchCondition) {
							break;
						}
					}
				}
				if (isMatchCondition) {
					filterMessage.add(message);
				}
			}
		}

		// only show the matched message
		Message[] returnValue = filterMessage.toArray(new Message[0]);
		if (returnValue != null) {
			// order the output
			Arrays.sort(returnValue, new Comparator<Message>() {
				@Override
				public int compare(Message o1, Message o2) {
					return (int) (o1.getOrder() - o2.getOrder());
				}
			});

		}
		return returnValue;
	}

	/**
	 * Adds the selection entries.
	 *
	 * @param e
	 *            the e
	 * @return true, if successful
	 */
	public boolean add(SelectionEntry e) {
		return selectionEntryList.add(e);
	}

	/**
	 * Adds the message.
	 *
	 * @param e
	 *            the e
	 * @return true, if successful
	 */
	public boolean add(Message e) {
		return messageList.add(e);
	}

	/**
	 * Filter by channel type. It will update the original object. To avoid
	 * updating the original object, please call {@link #clone()} before this.
	 *
	 * @param values
	 *            the values
	 * @return the selection page information
	 */
	public SelectionPageInfo filterByChannelType(IChannelType... values) {
		if (selectionEntryList == null || selectionEntryList.size() == 0) {
			//no entry in the selectionEntryList, do nothing
			return this;
		}
		if(values==null){
			values = new IChannelType[1];
			values[0] = null;
		}
		
		if(values.length==0){
			return this;
		}


		Iterator<SelectionEntry> i = selectionEntryList.iterator();
		while (i.hasNext()) {
			SelectionEntry entry = i.next();
			IChannelType entryValue = entry.getChannelType();

			boolean isMatch = false;
			if (entryValue == null) {
				// entryValue is empty
				for (IChannelType value : values) {
					if (value == null) {
						//  and user input null or empty string => pass
						isMatch = true;
						break;
					}
				}
			} else {
				// entryValue is not empty
				for (IChannelType value : values) {
					if (value != null && value == entryValue) {
						isMatch = true;
						break;
					}
				}
			}
			// remove entry if not match
			if (!isMatch) {
				// remove the entry
				i.remove();
			}
		}
		return this;
	}

	/**
	 * Filter by payment method code. It will update the original object. To
	 * avoid updating the original object, please call {@link #clone()} before
	 * this.
	 *
	 * @param values
	 *            the values
	 * @return the selection page information
	 */
	public SelectionPageInfo filterByPaymentMethodCode(String... values) {
		return filter(Field.PAYMENT_METHOD_CODE, values);
	}

	/**
	 * Filter by sub type. It will update the original object. To avoid
	 * updating the original object, please call {@link #clone()} before this.
	 *
	 * @param values the sub type values
	 * @return the selection page information
	 */
	public SelectionPageInfo filterBySubType(ISubType... values) {
		if (selectionEntryList == null || selectionEntryList.size() == 0) {
			//no entry in the selectionEntryList, do nothing
			return this;
		}
		if(values==null){
			values = new ISubType[1];
			values[0] = null;
		}
		
		if(values.length==0){
			return this;
		}
		Iterator<SelectionEntry> i = selectionEntryList.iterator();
		while (i.hasNext()) {
			SelectionEntry entry = i.next();
			ISubType entryValue = entry.getSubType();

			boolean isMatch = false;
			if (entryValue == null) {
				// entryValue is empty
				for (ISubType value : values) {
					if (value == null) {
						//  and user input null or empty string => pass
						isMatch = true;
						break;
					}
				}
			} else {
				// entryValue is not empty
				for (ISubType value : values) {
					if (value != null && value == entryValue) {
						isMatch = true;
						break;
					}
				}
			}
			// remove entry if not match
			if (!isMatch) {
				// remove the entry
				i.remove();
			}
		}
		return this;

	}

	/**
	 * Filter by FI code. It will update the original object. To avoid updating
	 * the original object, please call {@link #clone()} before this.
	 *
	 * @param values
	 *            the values
	 * @return the selection page information
	 */
	public SelectionPageInfo filterByFiCode(String... values) {
		return filter(Field.FI_CODE, values);
	}

	private SelectionPageInfo filter(Field field, String... values) {
		if (values == null) {
			values = new String[1];
			values[0] = null;
		}

		if (values.length == 0) {
			//user input nothing in the values, do nothing
			return this;
		}

		if (selectionEntryList == null || selectionEntryList.size() == 0) {
			//no entry in the selectionEntryList, do nothing
			return this;
		}

		Iterator<SelectionEntry> i = selectionEntryList.iterator();
		while (i.hasNext()) {
			SelectionEntry entry = i.next();
			String entryValue = null;
			if (field == Field.FI_CODE) {
				entryValue = entry.getFiCode();
			} else if (field == Field.PAYMENT_METHOD_CODE) {
				entryValue = entry.getPaymentMethodCode();
			}
			// for handle null value in entryValue
			if (entryValue == null) {
				entryValue = new String();
			} else {
				entryValue = entryValue.trim();
			}

			boolean isMatch = false;
			if (entryValue.length() == 0) {
				// entryValue is empty
				for (String value : values) {
					if (value == null || value.trim().length() == 0) {
						//  and user input null or empty string => pass
						isMatch = true;
						break;
					}
				}
			} else {
				// entryValue is not empty
				for (String value : values) {
					if (value != null && value.trim().equalsIgnoreCase(entryValue)) {
						isMatch = true;
						break;
					}
				}
			}
			// remove entry if not match
			if (!isMatch) {
				// remove the entry
				i.remove();
			}
		}
		return this;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	@Override
	public Object clone() throws CloneNotSupportedException {
		SelectionPageInfo returnValue = new SelectionPageInfo();
		if (this.selectionEntryList != null) {

			for (SelectionEntry i : this.selectionEntryList) {
				returnValue.add((SelectionEntry) i.clone());

			}

		}
		if (this.messageList != null) {
			for (Message i : this.messageList) {
				returnValue.add((Message) i.clone());
			}

		}
		return returnValue;
	}

}
